// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pk2 extends to9 {
    public final /* synthetic */ qk2 H;
    public final Context c;
    public final wda h;
    public ok2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public mv6 e = new mv6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public pk2(qk2 qk2Var, Context context) {
        this.H = qk2Var;
        this.c = context;
        wda wdaVar = new wda(true);
        this.h = wdaVar;
        wdaVar.a = new nk2(this);
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f != 1;
    }

    public final TLObject E(int i) {
        wda wdaVar = this.h;
        ArrayList arrayList = wdaVar.e;
        ArrayList arrayList2 = wdaVar.g;
        int size = arrayList2.size();
        if (size != 0) {
            int i2 = size + 1;
            if (i2 > i) {
                if (i != 0) {
                    return (TLObject) arrayList2.get(i - 1);
                }
                return null;
            }
            i -= i2;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i3 = size2 + 1;
            if (i3 > i) {
                if (i != 0) {
                    return (TLObject) this.d.get(i - 1);
                }
                return null;
            }
            i -= i3;
        }
        int size3 = arrayList.size();
        if (size3 == 0 || size3 + 1 <= i || i == 0) {
            return null;
        }
        return (TLObject) arrayList.get(i - 1);
    }

    public final void F(String str) {
        if (this.n != null) {
            Utilities.g.a(this.n);
            this.n = null;
        }
        this.d.clear();
        this.e.b();
        this.f.clear();
        this.h.f(null, null);
        wda wdaVar = this.h;
        qk2 qk2Var = this.H;
        byte b = 0;
        wdaVar.g(null, qk2Var.R != 0, false, true, false, hh2.T(qk2Var.n) ? this.H.Q : 0L, false, this.H.R, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.H.b.e(true, true);
        pv3 pv3Var = Utilities.g;
        ok2 ok2Var = new ok2(this, str, b);
        this.n = ok2Var;
        pv3Var.c(ok2Var, 300L);
    }

    @Override // zo9
    public final int b() {
        return this.r;
    }

    @Override // zo9
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // zo9
    public final void f() {
        ew ewVar;
        this.r = 0;
        wda wdaVar = this.h;
        int size = wdaVar.g.size();
        if (size != 0) {
            this.w = 0;
            this.r = size + 1 + this.r;
        } else {
            this.w = -1;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i = this.r;
            this.x = i;
            this.r = size2 + 1 + i;
        } else {
            this.x = -1;
        }
        int size3 = wdaVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        qk2 qk2Var = this.H;
        if (qk2Var.r1 && (ewVar = qk2Var.c) != null) {
            zo9 adapter = ewVar.getAdapter();
            pk2 pk2Var = qk2Var.e;
            if (adapter != pk2Var) {
                ew ewVar2 = qk2Var.c;
                ewVar2.a2 = true;
                ewVar2.b2 = false;
                ewVar2.setAdapter(pk2Var);
                qk2Var.c.setFastScrollVisible(false);
                qk2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0146 A[Catch: Exception -> 0x015e, TryCatch #0 {Exception -> 0x015e, blocks: (B:69:0x0135, B:71:0x0146, B:73:0x014c, B:74:0x0151, B:76:0x014f), top: B:68:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, yw6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        String str;
        TLObject tLObject;
        int size;
        String str2;
        boolean z;
        CharSequence charSequence;
        boolean z2;
        int i2;
        ?? r15;
        int C1;
        int size2;
        String str3;
        int C12;
        int size3;
        int i3;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        qk2 qk2Var = this.H;
        if (i4 != 0) {
            if (i4 == 1) {
                vh5 vh5Var = (vh5) view;
                if (i != this.w) {
                    if (i == this.y) {
                        vh5Var.setText(xo6.M0(2131749191, null));
                        return;
                    } else {
                        if (i == this.x) {
                            vh5Var.setText(xo6.M0(2131751703, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = qk2Var.R;
                if (i5 == 0) {
                    vh5Var.setText(xo6.M0(2131752387, null));
                    return;
                }
                if (i5 == 3) {
                    vh5Var.setText(xo6.M0(2131752233, null));
                    return;
                } else if (qk2Var.s) {
                    vh5Var.setText(xo6.M0(2131752214, null));
                    return;
                } else {
                    vh5Var.setText(xo6.M0(2131752308, null));
                    return;
                }
            }
            return;
        }
        TLObject E = E(i);
        boolean z3 = E instanceof TLRPC.User;
        TLObject tLObject2 = E;
        if (!z3) {
            if (E instanceof TLRPC.ChannelParticipant) {
                long F1 = fi7.F1(((TLRPC.ChannelParticipant) E).peer);
                if (F1 >= 0) {
                    TLRPC.User a2 = qk2Var.getMessagesController().a2(Long.valueOf(F1));
                    tLObject2 = a2;
                    if (a2 != null) {
                        str = uwc.p(a2);
                        tLObject = a2;
                    }
                } else {
                    TLRPC.Chat N0 = qk2Var.getMessagesController().N0(Long.valueOf(-F1));
                    tLObject2 = N0;
                    if (N0 != null) {
                        str = hh2.K(N0, false);
                        tLObject = N0;
                    }
                }
                wda wdaVar = this.h;
                size = wdaVar.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = wdaVar.n;
                        z = true;
                        if (!z && (size3 = this.d.size()) != 0) {
                            i3 = size3 + 1;
                            if (i3 <= i) {
                                charSequence = (CharSequence) this.f.get(i - 1);
                                if (charSequence != null && !TextUtils.isEmpty(str)) {
                                    if (charSequence.toString().startsWith("@" + str)) {
                                        i2 = i;
                                        z2 = true;
                                        r15 = 0;
                                        if (!z2 && str != null && (size2 = wdaVar.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = wdaVar.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                C12 = cn.C1(str, str3);
                                                if (C12 != -1) {
                                                    int length = str3.length();
                                                    if (C12 == 0) {
                                                        length++;
                                                    } else {
                                                        C12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new fx4(l8c.k6, null), C12, length + C12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                tk4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            C1 = cn.C1(str, str2);
                                            if (C1 != -1) {
                                                r15.setSpan(new fx4(l8c.k6, null), C1, str2.length() + C1, 33);
                                            }
                                        }
                                        ?? r14 = (yw6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = wdaVar.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    C12 = cn.C1(str, str3);
                                    if (C12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    C1 = cn.C1(str, str2);
                                    if (C1 != -1) {
                                    }
                                }
                                ?? r142 = (yw6) view;
                                r142.setTag(Integer.valueOf(i2));
                                r142.c(tLObject, r15, charSequence, false);
                            }
                            i -= i3;
                        }
                        charSequence = null;
                        z2 = z;
                        i2 = i;
                        r15 = 0;
                        if (!z2) {
                        }
                        if (str2 != null) {
                        }
                        ?? r1422 = (yw6) view;
                        r1422.setTag(Integer.valueOf(i2));
                        r1422.c(tLObject, r15, charSequence, false);
                    }
                    i -= i6;
                }
                str2 = null;
                z = false;
                if (!z) {
                    i3 = size3 + 1;
                    if (i3 <= i) {
                    }
                }
                charSequence = null;
                z2 = z;
                i2 = i;
                r15 = 0;
                if (!z2) {
                }
                if (str2 != null) {
                }
                ?? r14222 = (yw6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof TLRPC.ChatParticipant)) {
                return;
            } else {
                tLObject2 = qk2Var.getMessagesController().a2(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        wda wdaVar2 = this.h;
        size = wdaVar2.g.size();
        if (size != 0) {
        }
        str2 = null;
        z = false;
        if (!z) {
        }
        charSequence = null;
        z2 = z;
        i2 = i;
        r15 = 0;
        if (!z2) {
        }
        if (str2 != null) {
        }
        ?? r142222 = (yw6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        h8c h8cVar;
        qk2 qk2Var = this.H;
        if (i != 0) {
            h8cVar = ((e) qk2Var).resourceProvider;
            view = new vh5(26, h8cVar, this.c);
            view.setBackground(null);
        } else {
            yw6 yw6Var = new yw6(2, 2, null, this.c, qk2Var.h1 == 0);
            yw6Var.K = true;
            yw6Var.setDelegate(new nk2(this));
            view = yw6Var;
        }
        return new eo9(view);
    }
}
