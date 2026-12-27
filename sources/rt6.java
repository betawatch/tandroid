// default package

import android.app.Activity;
import android.os.Bundle;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rt6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
    }

    private final void a() {
        ((kq7) this.b).getNotificationCenter().k(e38.O2, (nrd) this.c, (mrd) this.d);
    }

    private final void b() {
        boolean z;
        kq7 kq7Var = (kq7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.c;
        fv6 fv6Var = kq7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof TL_account.RequirementToContact) {
                    TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList2.get(i);
                    if (!zfe.d((TL_account.RequirementToContact) fv6Var.f(longValue), requirementToContact)) {
                        if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                            fv6Var.l(longValue);
                        } else {
                            fv6Var.k(longValue, requirementToContact);
                        }
                        z = true;
                    }
                    TLRPC.UserFull c2 = kq7Var.c2(longValue);
                    if (c2 == null) {
                        at7 messagesStorage = kq7Var.getMessagesStorage();
                        messagesStorage.a.b(new zo6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 10));
                    } else if (zfe.a(c2, requirementToContact)) {
                        kq7Var.getMessagesStorage().q2(c2, true);
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            kq7Var.getNotificationCenter().k(e38.o3, new Object[0]);
        }
    }

    private final void c() {
        df[] dfVarArr = (df[]) this.b;
        boolean[] zArr = (boolean[]) this.c;
        e eVar = (e) this.d;
        df dfVar = dfVarArr[0];
        if (dfVar == null) {
            return;
        }
        dfVar.setOnCancelListener(new wq1(zArr, (byte) 4));
        eVar.showDialog(dfVarArr[0]);
    }

    private final void d() {
        boolean z;
        kq7 kq7Var = (kq7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        fv6 fv6Var = kq7Var.W;
        ArrayList arrayList = kq7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                TLRPC.Dialog dialog = (TLRPC.Dialog) fv6Var.f(keyAt);
                if (dialog == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((TLRPC.Dialog) arrayList.get(i2)).id == keyAt) {
                            fv6Var.k(keyAt, (TLRPC.Dialog) arrayList.get(i2));
                            dialog = (TLRPC.Dialog) arrayList.get(i2);
                            break;
                        }
                        i2++;
                    }
                }
                if (dialog == null) {
                    boolean z2 = a41.a;
                    kq7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = dialog.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    dialog.unread_count = valueAt;
                    boolean z3 = a41.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            kq7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = kq7Var.m0();
                            }
                        }
                    } else if (!dialog.unread_mark && valueAt != 0) {
                        kq7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = kq7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) fv6Var.f(longSparseIntArray2.keyAt(i4));
                if (dialog2 != null) {
                    dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (kq7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        kq7Var.getNotificationCenter().k(e38.g1, Long.valueOf(dialog2.id), 0L, Integer.valueOf(dialog2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            qp7[] qp7VarArr = kq7Var.Q;
                            if (i5 >= qp7VarArr.length) {
                                break;
                            }
                            qp7 qp7Var = qp7VarArr[i5];
                            if (qp7Var != null && (qp7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = kq7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            kq7Var.o5(null);
            kq7Var.getNotificationCenter().k(e38.r, new Object[0]);
        }
        kq7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            kq7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:375:0x0885, code lost:
    
        if (r7 != 3) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0895, code lost:
    
        if (r7 == 16) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x099d, code lost:
    
        if (r2 != 3) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x09ad, code lost:
    
        if (r2 == 16) goto L357;
     */
    /* JADX WARN: Removed duplicated region for block: B:349:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x08aa  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x09e5  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x09c2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        boolean z;
        byte b2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b3;
        boolean z2;
        byte b4;
        int i7;
        int i8;
        boolean z3;
        int i9;
        boolean z4;
        int i10;
        boolean z5;
        boolean z6;
        ArrayList arrayList;
        String str;
        byte b5 = this.a;
        byte b6 = 5;
        w23 w23Var = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        boolean z7 = true;
        switch (b5) {
            case 0:
                cu6 cu6Var = (cu6) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                byte b7 = cu6Var.l0;
                xu6 xu6Var = cu6Var.y0;
                cu6Var.y(false);
                cu6Var.j0 = false;
                if (tL_error == null) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    cu6Var.t();
                    cu6Var.s();
                    i2 = ((e) xu6Var).currentAccount;
                    mfe.h(i2).v(user);
                    i3 = ((e) xu6Var).currentAccount;
                    mfe.h(i3).u(true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(user);
                    i4 = ((e) xu6Var).currentAccount;
                    at7.b0(i4).r1(arrayList2, null, true, true);
                    i5 = ((e) xu6Var).currentAccount;
                    kq7.w1(i5).p4(user, false, false);
                    i6 = ((e) xu6Var).currentAccount;
                    e38.f(i6).k(49, new Object[0]);
                    xu6Var.getMessagesController().C4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b7 == 3) {
                        an.U();
                    }
                    cu6Var.o(new nt6(cu6Var, b6));
                    break;
                } else {
                    cu6Var.k0 = tL_error.text;
                    cu6Var.j0 = false;
                    xu6Var.b2(false, true);
                    if (b7 != 3 || ((i = cu6Var.m0) != 4 && i != 2 && i != 17 && i != 16)) {
                        if (b7 == 2) {
                            int i11 = cu6Var.m0;
                            b = 4;
                            if (i11 != 4) {
                                break;
                            }
                        } else {
                            b = 4;
                        }
                        if (b7 == b) {
                            int i12 = cu6Var.m0;
                            if (i12 != 2) {
                                if (i12 != 17) {
                                    break;
                                }
                            }
                        }
                        if (b7 == 15) {
                            z = true;
                            if (b7 != 2) {
                                b2 = 3;
                                if (b7 == 3) {
                                    an.C3(true);
                                    e38.e().a(cu6Var, e38.q4);
                                }
                                cu6Var.i0 = z;
                                if (b7 != b2) {
                                    if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, "InvalidPhoneNumber"));
                                    } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                                        cu6Var.x();
                                        break;
                                    } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                        cu6Var.c(true);
                                        xu6Var.a2(0, true, null, true);
                                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                                    } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, "FloodWait"));
                                    } else {
                                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                                    }
                                    int i13 = 0;
                                    while (true) {
                                        jo2 jo2Var = cu6Var.f;
                                        wo2[] wo2VarArr = jo2Var.f;
                                        if (i13 >= wo2VarArr.length) {
                                            jo2Var.e = false;
                                            wo2VarArr[0].requestFocus();
                                            break;
                                        } else {
                                            wo2VarArr[i13].setText("");
                                            i13++;
                                        }
                                    }
                                }
                            } else {
                                an.D3(true);
                                e38.e().a(cu6Var, e38.p4);
                            }
                        } else {
                            e38.e().a(cu6Var, e38.p4);
                            z = true;
                        }
                        b2 = 3;
                        cu6Var.i0 = z;
                        if (b7 != b2) {
                        }
                    }
                    cu6Var.r();
                    if (b7 == 15) {
                    }
                    b2 = 3;
                    cu6Var.i0 = z;
                    if (b7 != b2) {
                    }
                }
                break;
            case 1:
                cu6 cu6Var2 = (cu6) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                nrc nrcVar = (nrc) obj;
                byte b8 = cu6Var2.l0;
                xu6 xu6Var2 = cu6Var2.y0;
                cu6Var2.y(false);
                cu6Var2.j0 = false;
                if (tL_error2 == null) {
                    Activity parentActivity = xu6Var2.getParentActivity();
                    if (parentActivity != null) {
                        cu6Var2.o(new dt6((Object) cu6Var2, (Object) parentActivity, (byte) 4));
                        break;
                    }
                } else {
                    cu6Var2.k0 = tL_error2.text;
                    if (b8 != 3 || ((i8 = cu6Var2.m0) != 4 && i8 != 2 && i8 != 17 && i8 != 16)) {
                        if (b8 == 2) {
                            int i14 = cu6Var2.m0;
                            b3 = 4;
                            if (i14 != 4) {
                                break;
                            }
                        } else {
                            b3 = 4;
                        }
                        if (b8 == b3) {
                            int i15 = cu6Var2.m0;
                            if (i15 != 2) {
                                if (i15 != 17) {
                                    break;
                                }
                            }
                        }
                        if (b8 == 15) {
                            z2 = true;
                            if (b8 != 2) {
                                b4 = 3;
                                if (b8 == 3) {
                                    an.C3(true);
                                    e38.e().a(cu6Var2, e38.q4);
                                }
                                cu6Var2.i0 = z2;
                                if (b8 != b4) {
                                    i7 = ((e) xu6Var2).currentAccount;
                                    dl.c0(i7, tL_error2, xu6Var2, nrcVar, new Object[0]);
                                }
                                if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                    cu6Var2.x();
                                    break;
                                } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                    cu6Var2.c(true);
                                    xu6Var2.a2(0, true, null, true);
                                    break;
                                }
                            } else {
                                an.D3(true);
                                e38.e().a(cu6Var2, e38.p4);
                            }
                        } else {
                            e38.e().a(cu6Var2, e38.p4);
                            z2 = true;
                        }
                        b4 = 3;
                        cu6Var2.i0 = z2;
                        if (b8 != b4) {
                        }
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        cu6Var2.x();
                    }
                    cu6Var2.r();
                    if (b8 == 15) {
                    }
                    b4 = 3;
                    cu6Var2.i0 = z2;
                    if (b8 != b4) {
                    }
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    cu6Var2.x();
                }
                break;
            case 2:
                cu6 cu6Var3 = (cu6) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                orc orcVar = (orc) obj;
                cu6Var3.y(false);
                cu6Var3.j0 = false;
                xu6 xu6Var3 = cu6Var3.y0;
                if (tL_error3 == null) {
                    cu6Var3.o(new mr6(xu6Var3, (byte) 3));
                    break;
                } else if (xu6Var3.getParentActivity() != null) {
                    cu6Var3.k0 = tL_error3.text;
                    if (cu6Var3.l0 == 2) {
                        z3 = true;
                        an.D3(true);
                        e38.e().a(cu6Var3, e38.p4);
                    } else {
                        z3 = true;
                    }
                    cu6Var3.i0 = z3;
                    if (!tL_error3.text.contains("PHONE_CODE_EMPTY") && !tL_error3.text.contains("PHONE_CODE_INVALID")) {
                        if (!tL_error3.text.contains("PHONE_CODE_EXPIRED") && !"SIM_BIND_STATUS_INVALID".equals(tL_error3.text)) {
                            if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(tL_error3.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var3.getParentActivity());
                                String M0 = qo6.M0(2131744862, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = qo6.M0(2131744858, null);
                                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                xu6Var3.showDialog(dfVar, new yt6(cu6Var3, (byte) 1));
                                break;
                            } else {
                                i9 = ((e) xu6Var3).currentAccount;
                                dl.c0(i9, tL_error3, xu6Var3, orcVar, new Object[0]);
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xu6Var3.getParentActivity());
                            String M02 = qo6.M0(2131744874, null);
                            df dfVar2 = alertDialog$Builder2.a;
                            dfVar2.V = M02;
                            dfVar2.X = qo6.M0(2131744875, null);
                            alertDialog$Builder2.j(qo6.M0(2131747396, null), null);
                            xu6Var3.showDialog(dfVar2, new yt6(cu6Var3, (byte) 0));
                            break;
                        }
                    } else {
                        cu6Var3.x();
                        break;
                    }
                }
                break;
            case 3:
                cu6 cu6Var4 = (cu6) obj3;
                Bundle bundle = (Bundle) obj2;
                cu6Var4.u0 = bundle;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) ((TLObject) obj);
                cu6Var4.v0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    cu6Var4.m0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    cu6Var4.m0 = 16;
                }
                cu6Var4.y0.F1(bundle, tL_auth_sentCode, true);
                break;
            case 4:
                hu6 hu6Var = (hu6) obj3;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                z71 z71Var = hu6Var.b;
                xu6 xu6Var4 = hu6Var.w;
                hu6Var.s = -1;
                if (tLObject2 instanceof TLRPC.auth_SentCode) {
                    hu6Var.f = false;
                    z71Var.setLoading(false);
                    yw5 parentLayout = xu6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) xr1.n(1, fragmentStack);
                        ArrayList arrayList3 = new ArrayList(fragmentStack);
                        int size = arrayList3.size();
                        int i16 = 0;
                        while (i16 < size) {
                            Object obj4 = arrayList3.get(i16);
                            i16++;
                            e eVar2 = (e) obj4;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            z4 = true;
                            ((ActionBarLayout) parentLayout).k(true, false);
                            xu6Var4.F1(hu6Var.d, (TLRPC.auth_SentCode) tLObject2, z4);
                            break;
                        }
                    }
                    z4 = true;
                    xu6Var4.F1(hu6Var.d, (TLRPC.auth_SentCode) tLObject2, z4);
                } else if (tL_error4 != null) {
                    String str2 = tL_error4.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = tL_error4.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            hu6Var.e = tL_error4.text;
                            hu6Var.f = false;
                            z71Var.setLoading(false);
                            new x51(xu6Var4.d0, null).H(R.raw.error, qo6.a0(null, null, 2131743327, tL_error4.text));
                            break;
                        } else {
                            xu6Var4.a2(0, true, null, true);
                            xu6Var4.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, null));
                            break;
                        }
                    } else {
                        an.i3(new du6(hu6Var, (byte) 0), Integer.parseInt(tL_error4.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 5:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj2;
                wec wecVar = (wec) obj;
                xu6 xu6Var5 = ((hu6) obj3).w;
                xu6Var5.e = true;
                xu6 xu6Var6 = (xu6) LaunchActivity.N();
                if (xu6Var6 == null) {
                    i10 = ((e) xu6Var5).currentAccount;
                    xu6Var6 = new xu6(i10);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(xu6Var6);
                    }
                }
                xu6Var6.W1(tL_inputStorePaymentAuthCode.phone_number, wecVar.sent_code);
                break;
            case 6:
                wu6 wu6Var = (wu6) obj3;
                TLObject tLObject3 = (TLObject) obj;
                HashMap hashMap = (HashMap) obj2;
                uu6 uu6Var = wu6Var.a;
                if (tLObject3 != null) {
                    b6c b6cVar = (b6c) tLObject3;
                    if (uu6Var.length() == 0) {
                        String upperCase = b6cVar.country.toUpperCase();
                        ArrayList arrayList4 = wu6Var.K;
                        if (((String) hashMap.get(upperCase)) != null && arrayList4 != null) {
                            int i17 = 0;
                            while (true) {
                                if (i17 < arrayList4.size()) {
                                    if (arrayList4.get(i17) == null || !((w23) arrayList4.get(i17)).a.equals(upperCase)) {
                                        i17++;
                                    } else {
                                        w23Var = (w23) arrayList4.get(i17);
                                    }
                                }
                            }
                            if (w23Var != null) {
                                uu6Var.setText(w23Var.c);
                                wu6Var.I = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                jx6 jx6Var = (jx6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    jx6Var.getClass();
                    break;
                } else {
                    jx6 jx6Var2 = jx6Var.w0.a;
                    int i18 = 0;
                    while (true) {
                        ArrayList arrayList5 = jx6Var2.n0;
                        if (i18 >= arrayList5.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList5.get(i18)).link.equals(tL_chatInviteExported.link)) {
                            bx6 t0 = jx6Var2.t0();
                            arrayList5.remove(i18);
                            jx6Var2.v0(t0);
                            break;
                        } else {
                            i18++;
                        }
                    }
                }
            case 8:
                q57 q57Var = (q57) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                q57Var.U.put(str4, tL_messages_stickerSet);
                q57Var.V.k(tL_messages_stickerSet.set.id, str4);
                q57Var.getNotificationCenter().k(64, str4);
                break;
            case 9:
                ((q57) obj3).s2((TLRPC.Message) obj2, (String) obj);
                break;
            case 10:
                boolean z8 = false;
                q57 q57Var2 = (q57) obj3;
                ArrayList arrayList6 = (ArrayList) obj2;
                k37 k37Var = (k37) obj;
                int i19 = 0;
                while (i19 < arrayList6.size()) {
                    vh7 vh7Var = (vh7) arrayList6.get(i19);
                    TLRPC.TL_message f0 = q57Var2.getMessagesStorage().f0(vh7Var.i1(), vh7.E0(vh7Var.k));
                    TLRPC.Message message = vh7Var.k;
                    message.translatedToLanguage = f0.translatedToLanguage;
                    message.translatedText = f0.translatedText;
                    vh7Var.u6(z8);
                    i19++;
                    z8 = false;
                }
                k37Var.run();
                break;
            case 11:
                q57 q57Var3 = (q57) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                zs7 zs7Var = (zs7) obj;
                HashMap hashMap2 = q57Var3.D1;
                fv6 fv6Var = q57Var3.E1;
                fv6 fv6Var2 = q57Var3.C1;
                if (arrayList7 != null) {
                    int i20 = 0;
                    while (i20 < arrayList7.size()) {
                        int intValue = ((Integer) arrayList7.get(i20)).intValue();
                        long j = intValue;
                        zs7 zs7Var2 = (zs7) fv6Var.f(j);
                        if (zs7Var2 != null) {
                            hashMap2.remove(zs7Var2);
                            boolean z9 = r7;
                            z6 = z7;
                            ArrayList arrayList8 = (ArrayList) fv6Var2.f(zs7Var2.a);
                            z5 = z9;
                            if (arrayList8 != null) {
                                int i21 = z5 ? 1 : 0;
                                while (i21 < arrayList8.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList8.get(i21);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList8.remove(i21);
                                        i21--;
                                    }
                                    i21++;
                                }
                                if (arrayList8.isEmpty()) {
                                    fv6Var2.l(zs7Var2.a);
                                }
                            }
                            fv6Var.l(j);
                            e38 notificationCenter = q57Var3.getNotificationCenter();
                            Object[] objArr = new Object[2];
                            objArr[z5 ? 1 : 0] = null;
                            objArr[z6 ? 1 : 0] = zs7Var2;
                            notificationCenter.k(72, objArr);
                        } else {
                            z5 = r7;
                            z6 = z7;
                        }
                        i20++;
                        r7 = z5;
                        z7 = z6;
                    }
                    break;
                } else if (zs7Var != null) {
                    hashMap2.remove(zs7Var);
                    fv6Var2.l(zs7Var.a);
                    q57Var3.getNotificationCenter().k(72, null, zs7Var);
                    break;
                }
                break;
            case 12:
                q57 q57Var4 = (q57) obj3;
                TLObject tLObject4 = (TLObject) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (tLObject4 != null) {
                    boolean z10 = tLObject4 instanceof nhc;
                    c4a c4aVar = q57Var4.D0;
                    if (z10) {
                        c4aVar.a(((nhc) tLObject4).document);
                        break;
                    } else {
                        c4aVar.a(document);
                        break;
                    }
                }
                break;
            case 13:
                byte b9 = 4;
                q57 q57Var5 = (q57) obj3;
                y2c y2cVar = (y2c) obj2;
                String str5 = (String) obj;
                try {
                    if (!y2cVar.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = q57Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = q57Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        q57Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = y2cVar.keywords.size();
                        for (int i22 = 0; i22 < size2; i22++) {
                            v2c v2cVar = y2cVar.keywords.get(i22);
                            if (v2cVar instanceof w2c) {
                                w2c w2cVar = (w2c) v2cVar;
                                String lowerCase = w2cVar.keyword.toLowerCase();
                                int size3 = w2cVar.emoticons.size();
                                for (int i23 = 0; i23 < size3; i23++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, y2cVar.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, w2cVar.emoticons.get(i23));
                                    executeFast.step();
                                }
                            } else if (v2cVar instanceof x2c) {
                                x2c x2cVar = (x2c) v2cVar;
                                String lowerCase2 = x2cVar.keyword.toLowerCase();
                                int size4 = x2cVar.emoticons.size();
                                for (int i24 = 0; i24 < size4; i24++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, y2cVar.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, x2cVar.emoticons.get(i24));
                                    executeFast2.step();
                                }
                            }
                        }
                        q57Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = q57Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, y2cVar.lang_code);
                    executeFast3.bindInteger(3, y2cVar.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    an.h3(new e37(q57Var5, str5, b9));
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 14:
                xc7 xc7Var = (xc7) obj;
                ff3 ff3Var = ((f77) obj3).c;
                tq9 g = ((r06) obj2).g();
                dr drVar = ff3Var.d;
                td4 td4Var = ff3Var.h;
                td4Var.getClass();
                drVar.b = t06.q(g);
                if (!g.isEmpty()) {
                    drVar.e = (xc7) g.get(0);
                    xc7Var.getClass();
                    drVar.f = xc7Var;
                }
                if (((xc7) drVar.d) == null) {
                    drVar.d = dr.e(td4Var, (t06) drVar.b, (xc7) drVar.e, (xvd) drVar.a);
                }
                drVar.s(td4Var.y0());
                break;
            case 15:
                ab7 ab7Var = (ab7) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                gd4 gd4Var = ab7Var.u;
                if (gd4Var != null) {
                    ab7Var.t.p0(gd4Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    ab7Var.h.n0();
                    ab7Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 16:
                xa7 xa7Var = (xa7) obj3;
                z97 z97Var = (z97) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                ab7 ab7Var2 = xa7Var.b;
                if (ab7Var2.h(z97Var)) {
                    ab7Var2.a(keyEvent, false, false);
                } else {
                    sb7 sb7Var = ab7Var2.h;
                    tb7 tb7Var = z97Var.a;
                    tb7Var.getClass();
                    sb7Var.getClass();
                    sb7Var.g0(1, new eb7(sb7Var, (byte) 9), tb7Var, true);
                }
                xa7Var.a = null;
                break;
            case 17:
                ab7 ab7Var3 = (ab7) obj3;
                aa7 aa7Var = (aa7) obj;
                if (!ab7Var3.i()) {
                    ab7Var3.t();
                    l1h.b(ab7Var3.t, aa7Var);
                    break;
                }
                break;
            case 18:
                Pair pair = (Pair) obj2;
                ((hd7) obj3).b.i.m(((Integer) pair.first).intValue(), (xc7) pair.second, (vqh) obj);
                break;
            case 19:
                Pair pair2 = (Pair) obj2;
                ((hd7) obj3).b.i.a(((Integer) pair2.first).intValue(), (xc7) pair2.second, (Exception) obj);
                break;
            case 20:
                ue7 ue7Var = (ue7) obj3;
                String str6 = (String) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ue7Var.I0 = 0;
                if (str6.equals(ue7Var.H0) && (tLObject5 instanceof qnc)) {
                    qnc qncVar = (qnc) tLObject5;
                    ArrayList arrayList9 = ue7Var.E0;
                    int size5 = arrayList9 != null ? arrayList9.size() : 0;
                    ue7Var.F("sticker_search_".concat(str6), qncVar.stickers);
                    ArrayList arrayList10 = ue7Var.E0;
                    int size6 = arrayList10 != null ? arrayList10.size() : 0;
                    if (!ue7Var.s0 && (arrayList = ue7Var.E0) != null && !arrayList.isEmpty()) {
                        ue7Var.H();
                        ue7Var.Z.a(ue7Var.K() > 0);
                        ue7Var.s0 = true;
                    }
                    if (size5 != size6) {
                        ue7Var.f();
                        break;
                    }
                }
                break;
            case 21:
                ue7 ue7Var2 = (ue7) obj3;
                ue7Var2.t0 = null;
                ue7Var2.W((fv6) obj, (ArrayList) obj2, true);
                break;
            case 22:
                byte b10 = 3;
                zi7 zi7Var = (zi7) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject6 = (TLObject) obj;
                krd krdVar = zi7Var.c;
                TextView textView = zi7Var.f;
                TextView textView2 = zi7Var.e;
                if (tL_error5 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        textView2.setText(qo6.M0(2131746757, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        zi7Var.I = true;
                        textView2.setText(qo6.M0(2131746761, null));
                        textView.setText(qo6.M0(2131746759, null));
                    } else {
                        textView2.setText(qo6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new x51(j41.a(zi7Var.getContext()), krdVar).g0(tL_error5, false);
                    }
                } else if (tLObject6 instanceof j6c) {
                    long j2 = ((j6c) tLObject6).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i25 = calendar.get(6);
                        int i26 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i27 = calendar.get(6);
                        int i28 = calendar.get(1);
                        str = (i27 == i25 && i26 == i28) ? qo6.a0(null, null, 2131746758, qo6.D0().o0().format(new Date(j2))) : (i27 + 1 == i25 && i26 == i28) ? qo6.a0(null, null, 2131746756, qo6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? qo6.a0(null, null, 2131746760, qo6.D0().p0().format(new Date(j2)), qo6.D0().o0().format(new Date(j2))) : qo6.a0(null, null, 2131746760, qo6.D0().B0().format(new Date(j2)), qo6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = zi7Var.d.animate().alpha(1.0f);
                d93 d93Var = d93.h;
                g19.u(alpha, d93Var, 320L);
                zi7Var.h.animate().alpha(0.0f).setInterpolator(d93Var).setDuration(320L).start();
                if (zi7Var.I) {
                    int i29 = ord.c6;
                    e4a W = ord.W(ord.u0(i29, krdVar), 6, 0);
                    msd M = qsd.M(i29);
                    zi7Var.setBackground(W);
                    qsd.j(zi7Var, W, null, M, krdVar);
                    zi7Var.setOnClickListener(new pw6(zi7Var, b10));
                    break;
                } else {
                    zi7Var.setBackground(null);
                    zi7Var.setOnClickListener(null);
                    break;
                }
            case 23:
                kq7 kq7Var = (kq7) obj3;
                long[] jArr = (long[]) obj2;
                scc sccVar = (scc) obj;
                int i30 = (int) jArr[1];
                kq7Var.getSendMessagesHelper().c0(i30);
                kq7Var.getSendMessagesHelper().h0(i30, false);
                e38 notificationCenter2 = kq7Var.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i30);
                Integer valueOf2 = Integer.valueOf(sccVar.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter2.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                kq7Var.getNotificationCenter().k(22, Integer.valueOf(i30), Integer.valueOf(sccVar.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 24:
                a();
                break;
            case 25:
                b();
                break;
            case 26:
                c();
                break;
            case 27:
                d();
                break;
            case 28:
                ((kq7) obj3).getConnectionsManager().sendRequest((gyc) obj2, (on7) obj);
                break;
            default:
                ((kq7) obj3).getConnectionsManager().sendRequest((s4d) obj2, (wn3) obj);
                break;
        }
    }

    public /* synthetic */ rt6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
