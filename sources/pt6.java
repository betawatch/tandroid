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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pt6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        ((wp7) this.b).getNotificationCenter().k(q28.O2, (eqd) this.c, (dqd) this.d);
    }

    private final void b() {
        boolean z;
        wp7 wp7Var = (wp7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.c;
        dv6 dv6Var = wp7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof TL_account.RequirementToContact) {
                    TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList2.get(i);
                    if (!nee.d((TL_account.RequirementToContact) dv6Var.f(longValue), requirementToContact)) {
                        if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                            dv6Var.l(longValue);
                        } else {
                            dv6Var.k(longValue, requirementToContact);
                        }
                        z = true;
                    }
                    TLRPC.UserFull c2 = wp7Var.c2(longValue);
                    if (c2 == null) {
                        ms7 messagesStorage = wp7Var.getMessagesStorage();
                        messagesStorage.a.b(new xo6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 10));
                    } else if (nee.a(c2, requirementToContact)) {
                        wp7Var.getMessagesStorage().q2(c2, true);
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            wp7Var.getNotificationCenter().k(q28.o3, new Object[0]);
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
        dfVar.setOnCancelListener(new vq1(zArr, (byte) 4));
        eVar.showDialog(dfVarArr[0]);
    }

    private final void d() {
        boolean z;
        wp7 wp7Var = (wp7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        dv6 dv6Var = wp7Var.W;
        ArrayList arrayList = wp7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                TLRPC.Dialog dialog = (TLRPC.Dialog) dv6Var.f(keyAt);
                if (dialog == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((TLRPC.Dialog) arrayList.get(i2)).id == keyAt) {
                            dv6Var.k(keyAt, (TLRPC.Dialog) arrayList.get(i2));
                            dialog = (TLRPC.Dialog) arrayList.get(i2);
                            break;
                        }
                        i2++;
                    }
                }
                if (dialog == null) {
                    boolean z2 = z31.a;
                    wp7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = dialog.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    dialog.unread_count = valueAt;
                    boolean z3 = z31.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            wp7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = wp7Var.m0();
                            }
                        }
                    } else if (!dialog.unread_mark && valueAt != 0) {
                        wp7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = wp7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) dv6Var.f(longSparseIntArray2.keyAt(i4));
                if (dialog2 != null) {
                    dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (wp7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        wp7Var.getNotificationCenter().k(q28.g1, Long.valueOf(dialog2.id), 0L, Integer.valueOf(dialog2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            cp7[] cp7VarArr = wp7Var.Q;
                            if (i5 >= cp7VarArr.length) {
                                break;
                            }
                            cp7 cp7Var = cp7VarArr[i5];
                            if (cp7Var != null && (cp7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = wp7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            wp7Var.o5(null);
            wp7Var.getNotificationCenter().k(q28.r, new Object[0]);
        }
        wp7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            wp7Var.getNotificationsController().J(longSparseIntArray);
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
        v23 v23Var = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        boolean z7 = true;
        switch (b5) {
            case 0:
                au6 au6Var = (au6) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                byte b7 = au6Var.l0;
                vu6 vu6Var = au6Var.y0;
                au6Var.y(false);
                au6Var.j0 = false;
                if (tL_error == null) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    au6Var.t();
                    au6Var.s();
                    i2 = ((e) vu6Var).currentAccount;
                    aee.h(i2).v(user);
                    i3 = ((e) vu6Var).currentAccount;
                    aee.h(i3).u(true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(user);
                    i4 = ((e) vu6Var).currentAccount;
                    ms7.b0(i4).r1(arrayList2, null, true, true);
                    i5 = ((e) vu6Var).currentAccount;
                    wp7.w1(i5).p4(user, false, false);
                    i6 = ((e) vu6Var).currentAccount;
                    q28.f(i6).k(49, new Object[0]);
                    vu6Var.getMessagesController().C4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b7 == 3) {
                        an.U();
                    }
                    au6Var.o(new lt6(au6Var, b6));
                    break;
                } else {
                    au6Var.k0 = tL_error.text;
                    au6Var.j0 = false;
                    vu6Var.b2(false, true);
                    if (b7 != 3 || ((i = au6Var.m0) != 4 && i != 2 && i != 17 && i != 16)) {
                        if (b7 == 2) {
                            int i11 = au6Var.m0;
                            b = 4;
                            if (i11 != 4) {
                                break;
                            }
                        } else {
                            b = 4;
                        }
                        if (b7 == b) {
                            int i12 = au6Var.m0;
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
                                    q28.e().a(au6Var, q28.q4);
                                }
                                au6Var.i0 = z;
                                if (b7 != b2) {
                                    if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748821, "InvalidPhoneNumber"));
                                    } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                                        au6Var.x();
                                        break;
                                    } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                        au6Var.c(true);
                                        vu6Var.a2(0, true, null, true);
                                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                                    } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, "FloodWait"));
                                    } else {
                                        vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                                    }
                                    int i13 = 0;
                                    while (true) {
                                        io2 io2Var = au6Var.f;
                                        vo2[] vo2VarArr = io2Var.f;
                                        if (i13 >= vo2VarArr.length) {
                                            io2Var.e = false;
                                            vo2VarArr[0].requestFocus();
                                            break;
                                        } else {
                                            vo2VarArr[i13].setText("");
                                            i13++;
                                        }
                                    }
                                }
                            } else {
                                an.D3(true);
                                q28.e().a(au6Var, q28.p4);
                            }
                        } else {
                            q28.e().a(au6Var, q28.p4);
                            z = true;
                        }
                        b2 = 3;
                        au6Var.i0 = z;
                        if (b7 != b2) {
                        }
                    }
                    au6Var.r();
                    if (b7 == 15) {
                    }
                    b2 = 3;
                    au6Var.i0 = z;
                    if (b7 != b2) {
                    }
                }
                break;
            case 1:
                au6 au6Var2 = (au6) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                fqc fqcVar = (fqc) obj;
                byte b8 = au6Var2.l0;
                vu6 vu6Var2 = au6Var2.y0;
                au6Var2.y(false);
                au6Var2.j0 = false;
                if (tL_error2 == null) {
                    Activity parentActivity = vu6Var2.getParentActivity();
                    if (parentActivity != null) {
                        au6Var2.o(new bt6((Object) au6Var2, (Object) parentActivity, (byte) 4));
                        break;
                    }
                } else {
                    au6Var2.k0 = tL_error2.text;
                    if (b8 != 3 || ((i8 = au6Var2.m0) != 4 && i8 != 2 && i8 != 17 && i8 != 16)) {
                        if (b8 == 2) {
                            int i14 = au6Var2.m0;
                            b3 = 4;
                            if (i14 != 4) {
                                break;
                            }
                        } else {
                            b3 = 4;
                        }
                        if (b8 == b3) {
                            int i15 = au6Var2.m0;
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
                                    q28.e().a(au6Var2, q28.q4);
                                }
                                au6Var2.i0 = z2;
                                if (b8 != b4) {
                                    i7 = ((e) vu6Var2).currentAccount;
                                    dl.c0(i7, tL_error2, vu6Var2, fqcVar, new Object[0]);
                                }
                                if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                    au6Var2.x();
                                    break;
                                } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                    au6Var2.c(true);
                                    vu6Var2.a2(0, true, null, true);
                                    break;
                                }
                            } else {
                                an.D3(true);
                                q28.e().a(au6Var2, q28.p4);
                            }
                        } else {
                            q28.e().a(au6Var2, q28.p4);
                            z2 = true;
                        }
                        b4 = 3;
                        au6Var2.i0 = z2;
                        if (b8 != b4) {
                        }
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        au6Var2.x();
                    }
                    au6Var2.r();
                    if (b8 == 15) {
                    }
                    b4 = 3;
                    au6Var2.i0 = z2;
                    if (b8 != b4) {
                    }
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    au6Var2.x();
                }
                break;
            case 2:
                au6 au6Var3 = (au6) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                gqc gqcVar = (gqc) obj;
                au6Var3.y(false);
                au6Var3.j0 = false;
                vu6 vu6Var3 = au6Var3.y0;
                if (tL_error3 == null) {
                    au6Var3.o(new kr6(vu6Var3, (byte) 3));
                    break;
                } else if (vu6Var3.getParentActivity() != null) {
                    au6Var3.k0 = tL_error3.text;
                    if (au6Var3.l0 == 2) {
                        z3 = true;
                        an.D3(true);
                        q28.e().a(au6Var3, q28.p4);
                    } else {
                        z3 = true;
                    }
                    au6Var3.i0 = z3;
                    if (!tL_error3.text.contains("PHONE_CODE_EMPTY") && !tL_error3.text.contains("PHONE_CODE_INVALID")) {
                        if (!tL_error3.text.contains("PHONE_CODE_EXPIRED") && !"SIM_BIND_STATUS_INVALID".equals(tL_error3.text)) {
                            if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(tL_error3.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vu6Var3.getParentActivity());
                                String M0 = oo6.M0(2131744862, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = oo6.M0(2131744858, null);
                                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                vu6Var3.showDialog(dfVar, new wt6(au6Var3, (byte) 1));
                                break;
                            } else {
                                i9 = ((e) vu6Var3).currentAccount;
                                dl.c0(i9, tL_error3, vu6Var3, gqcVar, new Object[0]);
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vu6Var3.getParentActivity());
                            String M02 = oo6.M0(2131744874, null);
                            df dfVar2 = alertDialog$Builder2.a;
                            dfVar2.V = M02;
                            dfVar2.X = oo6.M0(2131744875, null);
                            alertDialog$Builder2.j(oo6.M0(2131747396, null), null);
                            vu6Var3.showDialog(dfVar2, new wt6(au6Var3, (byte) 0));
                            break;
                        }
                    } else {
                        au6Var3.x();
                        break;
                    }
                }
                break;
            case 3:
                au6 au6Var4 = (au6) obj3;
                Bundle bundle = (Bundle) obj2;
                au6Var4.u0 = bundle;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) ((TLObject) obj);
                au6Var4.v0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    au6Var4.m0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    au6Var4.m0 = 16;
                }
                au6Var4.y0.F1(bundle, tL_auth_sentCode, true);
                break;
            case 4:
                fu6 fu6Var = (fu6) obj3;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                y71 y71Var = fu6Var.b;
                vu6 vu6Var4 = fu6Var.w;
                fu6Var.s = -1;
                if (tLObject2 instanceof TLRPC.auth_SentCode) {
                    fu6Var.f = false;
                    y71Var.setLoading(false);
                    ww5 parentLayout = vu6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) wr1.n(1, fragmentStack);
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
                            vu6Var4.F1(fu6Var.d, (TLRPC.auth_SentCode) tLObject2, z4);
                            break;
                        }
                    }
                    z4 = true;
                    vu6Var4.F1(fu6Var.d, (TLRPC.auth_SentCode) tLObject2, z4);
                } else if (tL_error4 != null) {
                    String str2 = tL_error4.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = tL_error4.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            fu6Var.e = tL_error4.text;
                            fu6Var.f = false;
                            y71Var.setLoading(false);
                            new w51(vu6Var4.d0, null).H(R.raw.error, oo6.a0(null, null, 2131743327, tL_error4.text));
                            break;
                        } else {
                            vu6Var4.a2(0, true, null, true);
                            vu6Var4.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, null));
                            break;
                        }
                    } else {
                        an.i3(new bu6(fu6Var, (byte) 0), Integer.parseInt(tL_error4.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 5:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj2;
                odc odcVar = (odc) obj;
                vu6 vu6Var5 = ((fu6) obj3).w;
                vu6Var5.e = true;
                vu6 vu6Var6 = (vu6) LaunchActivity.N();
                if (vu6Var6 == null) {
                    i10 = ((e) vu6Var5).currentAccount;
                    vu6Var6 = new vu6(i10);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(vu6Var6);
                    }
                }
                vu6Var6.W1(tL_inputStorePaymentAuthCode.phone_number, odcVar.sent_code);
                break;
            case 6:
                uu6 uu6Var = (uu6) obj3;
                TLObject tLObject3 = (TLObject) obj;
                HashMap hashMap = (HashMap) obj2;
                su6 su6Var = uu6Var.a;
                if (tLObject3 != null) {
                    t4c t4cVar = (t4c) tLObject3;
                    if (su6Var.length() == 0) {
                        String upperCase = t4cVar.country.toUpperCase();
                        ArrayList arrayList4 = uu6Var.K;
                        if (((String) hashMap.get(upperCase)) != null && arrayList4 != null) {
                            int i17 = 0;
                            while (true) {
                                if (i17 < arrayList4.size()) {
                                    if (arrayList4.get(i17) == null || !((v23) arrayList4.get(i17)).a.equals(upperCase)) {
                                        i17++;
                                    } else {
                                        v23Var = (v23) arrayList4.get(i17);
                                    }
                                }
                            }
                            if (v23Var != null) {
                                su6Var.setText(v23Var.c);
                                uu6Var.I = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                hx6 hx6Var = (hx6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    hx6Var.getClass();
                    break;
                } else {
                    hx6 hx6Var2 = hx6Var.w0.a;
                    int i18 = 0;
                    while (true) {
                        ArrayList arrayList5 = hx6Var2.n0;
                        if (i18 >= arrayList5.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList5.get(i18)).link.equals(tL_chatInviteExported.link)) {
                            zw6 t0 = hx6Var2.t0();
                            arrayList5.remove(i18);
                            hx6Var2.v0(t0);
                            break;
                        } else {
                            i18++;
                        }
                    }
                }
            case 8:
                c57 c57Var = (c57) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                c57Var.U.put(str4, tL_messages_stickerSet);
                c57Var.V.k(tL_messages_stickerSet.set.id, str4);
                c57Var.getNotificationCenter().k(64, str4);
                break;
            case 9:
                ((c57) obj3).s2((TLRPC.Message) obj2, (String) obj);
                break;
            case 10:
                boolean z8 = false;
                c57 c57Var2 = (c57) obj3;
                ArrayList arrayList6 = (ArrayList) obj2;
                w27 w27Var = (w27) obj;
                int i19 = 0;
                while (i19 < arrayList6.size()) {
                    hh7 hh7Var = (hh7) arrayList6.get(i19);
                    TLRPC.TL_message f0 = c57Var2.getMessagesStorage().f0(hh7Var.i1(), hh7.E0(hh7Var.k));
                    TLRPC.Message message = hh7Var.k;
                    message.translatedToLanguage = f0.translatedToLanguage;
                    message.translatedText = f0.translatedText;
                    hh7Var.u6(z8);
                    i19++;
                    z8 = false;
                }
                w27Var.run();
                break;
            case 11:
                c57 c57Var3 = (c57) obj3;
                ArrayList arrayList7 = (ArrayList) obj2;
                ls7 ls7Var = (ls7) obj;
                HashMap hashMap2 = c57Var3.D1;
                dv6 dv6Var = c57Var3.E1;
                dv6 dv6Var2 = c57Var3.C1;
                if (arrayList7 != null) {
                    int i20 = 0;
                    while (i20 < arrayList7.size()) {
                        int intValue = ((Integer) arrayList7.get(i20)).intValue();
                        long j = intValue;
                        ls7 ls7Var2 = (ls7) dv6Var.f(j);
                        if (ls7Var2 != null) {
                            hashMap2.remove(ls7Var2);
                            boolean z9 = r7;
                            z6 = z7;
                            ArrayList arrayList8 = (ArrayList) dv6Var2.f(ls7Var2.a);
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
                                    dv6Var2.l(ls7Var2.a);
                                }
                            }
                            dv6Var.l(j);
                            q28 notificationCenter = c57Var3.getNotificationCenter();
                            Object[] objArr = new Object[2];
                            objArr[z5 ? 1 : 0] = null;
                            objArr[z6 ? 1 : 0] = ls7Var2;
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
                } else if (ls7Var != null) {
                    hashMap2.remove(ls7Var);
                    dv6Var2.l(ls7Var.a);
                    c57Var3.getNotificationCenter().k(72, null, ls7Var);
                    break;
                }
                break;
            case 12:
                c57 c57Var4 = (c57) obj3;
                TLObject tLObject4 = (TLObject) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (tLObject4 != null) {
                    boolean z10 = tLObject4 instanceof fgc;
                    d3a d3aVar = c57Var4.D0;
                    if (z10) {
                        d3aVar.a(((fgc) tLObject4).document);
                        break;
                    } else {
                        d3aVar.a(document);
                        break;
                    }
                }
                break;
            case 13:
                byte b9 = 4;
                c57 c57Var5 = (c57) obj3;
                r1c r1cVar = (r1c) obj2;
                String str5 = (String) obj;
                try {
                    if (!r1cVar.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = c57Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = c57Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        c57Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = r1cVar.keywords.size();
                        for (int i22 = 0; i22 < size2; i22++) {
                            o1c o1cVar = r1cVar.keywords.get(i22);
                            if (o1cVar instanceof p1c) {
                                p1c p1cVar = (p1c) o1cVar;
                                String lowerCase = p1cVar.keyword.toLowerCase();
                                int size3 = p1cVar.emoticons.size();
                                for (int i23 = 0; i23 < size3; i23++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, r1cVar.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, p1cVar.emoticons.get(i23));
                                    executeFast.step();
                                }
                            } else if (o1cVar instanceof q1c) {
                                q1c q1cVar = (q1c) o1cVar;
                                String lowerCase2 = q1cVar.keyword.toLowerCase();
                                int size4 = q1cVar.emoticons.size();
                                for (int i24 = 0; i24 < size4; i24++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, r1cVar.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, q1cVar.emoticons.get(i24));
                                    executeFast2.step();
                                }
                            }
                        }
                        c57Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = c57Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, r1cVar.lang_code);
                    executeFast3.bindInteger(3, r1cVar.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    an.h3(new q27(c57Var5, str5, b9));
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 14:
                jc7 jc7Var = (jc7) obj;
                ef3 ef3Var = ((r67) obj3).c;
                up9 g = ((p06) obj2).g();
                dr drVar = ef3Var.d;
                sd4 sd4Var = ef3Var.h;
                sd4Var.getClass();
                drVar.b = r06.q(g);
                if (!g.isEmpty()) {
                    drVar.e = (jc7) g.get(0);
                    jc7Var.getClass();
                    drVar.f = jc7Var;
                }
                if (((jc7) drVar.d) == null) {
                    drVar.d = dr.e(sd4Var, (r06) drVar.b, (jc7) drVar.e, (kud) drVar.a);
                }
                drVar.s(sd4Var.y0());
                break;
            case 15:
                ma7 ma7Var = (ma7) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                fd4 fd4Var = ma7Var.u;
                if (fd4Var != null) {
                    ma7Var.t.p0(fd4Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    ma7Var.h.n0();
                    ma7Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 16:
                ja7 ja7Var = (ja7) obj3;
                l97 l97Var = (l97) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                ma7 ma7Var2 = ja7Var.b;
                if (ma7Var2.h(l97Var)) {
                    ma7Var2.a(keyEvent, false, false);
                } else {
                    eb7 eb7Var = ma7Var2.h;
                    fb7 fb7Var = l97Var.a;
                    fb7Var.getClass();
                    eb7Var.getClass();
                    eb7Var.g0(1, new qa7(eb7Var, (byte) 9), fb7Var, true);
                }
                ja7Var.a = null;
                break;
            case 17:
                ma7 ma7Var3 = (ma7) obj3;
                m97 m97Var = (m97) obj;
                if (!ma7Var3.i()) {
                    ma7Var3.t();
                    xzg.b(ma7Var3.t, m97Var);
                    break;
                }
                break;
            case 18:
                Pair pair = (Pair) obj2;
                ((tc7) obj3).b.i.m(((Integer) pair.first).intValue(), (jc7) pair.second, (gph) obj);
                break;
            case 19:
                Pair pair2 = (Pair) obj2;
                ((tc7) obj3).b.i.a(((Integer) pair2.first).intValue(), (jc7) pair2.second, (Exception) obj);
                break;
            case 20:
                ge7 ge7Var = (ge7) obj3;
                String str6 = (String) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ge7Var.I0 = 0;
                if (str6.equals(ge7Var.H0) && (tLObject5 instanceof imc)) {
                    imc imcVar = (imc) tLObject5;
                    ArrayList arrayList9 = ge7Var.E0;
                    int size5 = arrayList9 != null ? arrayList9.size() : 0;
                    ge7Var.F("sticker_search_".concat(str6), imcVar.stickers);
                    ArrayList arrayList10 = ge7Var.E0;
                    int size6 = arrayList10 != null ? arrayList10.size() : 0;
                    if (!ge7Var.s0 && (arrayList = ge7Var.E0) != null && !arrayList.isEmpty()) {
                        ge7Var.H();
                        ge7Var.Z.a(ge7Var.K() > 0);
                        ge7Var.s0 = true;
                    }
                    if (size5 != size6) {
                        ge7Var.f();
                        break;
                    }
                }
                break;
            case 21:
                ge7 ge7Var2 = (ge7) obj3;
                ge7Var2.t0 = null;
                ge7Var2.W((dv6) obj, (ArrayList) obj2, true);
                break;
            case 22:
                byte b10 = 3;
                li7 li7Var = (li7) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject6 = (TLObject) obj;
                bqd bqdVar = li7Var.c;
                TextView textView = li7Var.f;
                TextView textView2 = li7Var.e;
                if (tL_error5 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        textView2.setText(oo6.M0(2131746757, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        li7Var.I = true;
                        textView2.setText(oo6.M0(2131746761, null));
                        textView.setText(oo6.M0(2131746759, null));
                    } else {
                        textView2.setText(oo6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new w51(i41.a(li7Var.getContext()), bqdVar).g0(tL_error5, false);
                    }
                } else if (tLObject6 instanceof b5c) {
                    long j2 = ((b5c) tLObject6).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i25 = calendar.get(6);
                        int i26 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i27 = calendar.get(6);
                        int i28 = calendar.get(1);
                        str = (i27 == i25 && i26 == i28) ? oo6.a0(null, null, 2131746758, oo6.D0().o0().format(new Date(j2))) : (i27 + 1 == i25 && i26 == i28) ? oo6.a0(null, null, 2131746756, oo6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? oo6.a0(null, null, 2131746760, oo6.D0().p0().format(new Date(j2)), oo6.D0().o0().format(new Date(j2))) : oo6.a0(null, null, 2131746760, oo6.D0().B0().format(new Date(j2)), oo6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        lk4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = li7Var.d.animate().alpha(1.0f);
                c93 c93Var = c93.h;
                g09.u(alpha, c93Var, 320L);
                li7Var.h.animate().alpha(0.0f).setInterpolator(c93Var).setDuration(320L).start();
                if (li7Var.I) {
                    int i29 = fqd.c6;
                    f3a W = fqd.W(fqd.u0(i29, bqdVar), 6, 0);
                    drd M = hrd.M(i29);
                    li7Var.setBackground(W);
                    hrd.j(li7Var, W, null, M, bqdVar);
                    li7Var.setOnClickListener(new nw6(li7Var, b10));
                    break;
                } else {
                    li7Var.setBackground(null);
                    li7Var.setOnClickListener(null);
                    break;
                }
            case 23:
                wp7 wp7Var = (wp7) obj3;
                long[] jArr = (long[]) obj2;
                kbc kbcVar = (kbc) obj;
                int i30 = (int) jArr[1];
                wp7Var.getSendMessagesHelper().c0(i30);
                wp7Var.getSendMessagesHelper().h0(i30, false);
                q28 notificationCenter2 = wp7Var.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i30);
                Integer valueOf2 = Integer.valueOf(kbcVar.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter2.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                wp7Var.getNotificationCenter().k(22, Integer.valueOf(i30), Integer.valueOf(kbcVar.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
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
                ((wp7) obj3).getConnectionsManager().sendRequest((ywc) obj2, (zm7) obj);
                break;
            default:
                ((wp7) obj3).getConnectionsManager().sendRequest((k3d) obj2, (vn3) obj);
                break;
        }
    }

    public /* synthetic */ pt6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
    }
}
