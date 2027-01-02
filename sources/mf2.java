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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mf2 extends z79 {
    public final /* synthetic */ nf2 H;
    public final Context c;
    public final jv9 h;
    public lf2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public xj6 e = new xj6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public mf2(nf2 nf2Var, Context context) {
        this.H = nf2Var;
        this.c = context;
        jv9 jv9Var = new jv9(true);
        this.h = jv9Var;
        jv9Var.a = new kf2(this);
    }

    @Override // d89
    public final void A(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof il6) {
            ((il6) view).a();
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f != 1;
    }

    public final TLObject E(int i) {
        jv9 jv9Var = this.h;
        ArrayList arrayList = jv9Var.e;
        ArrayList arrayList2 = jv9Var.g;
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
        jv9 jv9Var = this.h;
        nf2 nf2Var = this.H;
        byte b = 0;
        jv9Var.g(null, nf2Var.R != 0, false, true, false, lc2.T(nf2Var.n) ? this.H.Q : 0L, false, this.H.R, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.H.b.e(true, true);
        kp3 kp3Var = Utilities.g;
        lf2 lf2Var = new lf2(this, str, b);
        this.n = lf2Var;
        kp3Var.c(lf2Var, 300L);
    }

    @Override // d89
    public final int b() {
        return this.r;
    }

    @Override // d89
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // d89
    public final void f() {
        pv pvVar;
        this.r = 0;
        jv9 jv9Var = this.h;
        int size = jv9Var.g.size();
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
        int size3 = jv9Var.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        nf2 nf2Var = this.H;
        if (nf2Var.r1 && (pvVar = nf2Var.c) != null) {
            d89 adapter = pvVar.getAdapter();
            mf2 mf2Var = nf2Var.e;
            if (adapter != mf2Var) {
                pv pvVar2 = nf2Var.c;
                pvVar2.a2 = true;
                pvVar2.b2 = false;
                pvVar2.setAdapter(mf2Var);
                nf2Var.c.setFastScrollVisible(false);
                nf2Var.c.setVerticalScrollBarEnabled(true);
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
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, il6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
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
        int i4 = z89Var.f;
        View view = z89Var.a;
        nf2 nf2Var = this.H;
        if (i4 != 0) {
            if (i4 == 1) {
                u85 u85Var = (u85) view;
                if (i != this.w) {
                    if (i == this.y) {
                        u85Var.setText(md6.M0(2131749194, null));
                        return;
                    } else {
                        if (i == this.x) {
                            u85Var.setText(md6.M0(2131751703, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = nf2Var.R;
                if (i5 == 0) {
                    u85Var.setText(md6.M0(2131752387, null));
                    return;
                }
                if (i5 == 3) {
                    u85Var.setText(md6.M0(2131752233, null));
                    return;
                } else if (nf2Var.s) {
                    u85Var.setText(md6.M0(2131752214, null));
                    return;
                } else {
                    u85Var.setText(md6.M0(2131752308, null));
                    return;
                }
            }
            return;
        }
        TLObject E = E(i);
        boolean z3 = E instanceof w8d;
        TLObject tLObject2 = E;
        if (!z3) {
            if (E instanceof TLRPC.ChannelParticipant) {
                long G1 = n57.G1(((TLRPC.ChannelParticipant) E).peer);
                if (G1 >= 0) {
                    w8d b2 = nf2Var.getMessagesController().b2(Long.valueOf(G1));
                    tLObject2 = b2;
                    if (b2 != null) {
                        str = hif.p(b2);
                        tLObject = b2;
                    }
                } else {
                    jlb O0 = nf2Var.getMessagesController().O0(Long.valueOf(-G1));
                    tLObject2 = O0;
                    if (O0 != null) {
                        str = lc2.K(false, O0);
                        tLObject = O0;
                    }
                }
                jv9 jv9Var = this.h;
                size = jv9Var.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = jv9Var.n;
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
                                        if (!z2 && str != null && (size2 = jv9Var.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = jv9Var.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                C12 = pm.C1(str, str3);
                                                if (C12 != -1) {
                                                    int length = str3.length();
                                                    if (C12 == 0) {
                                                        length++;
                                                    } else {
                                                        C12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new to4(eve.k6, null), C12, length + C12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                xc4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            C1 = pm.C1(str, str2);
                                            if (C1 != -1) {
                                                r15.setSpan(new to4(eve.k6, null), C1, str2.length() + C1, 33);
                                            }
                                        }
                                        ?? r14 = (il6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = jv9Var.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    C12 = pm.C1(str, str3);
                                    if (C12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    C1 = pm.C1(str, str2);
                                    if (C1 != -1) {
                                    }
                                }
                                ?? r142 = (il6) view;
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
                        ?? r1422 = (il6) view;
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
                ?? r14222 = (il6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof qnb)) {
                return;
            } else {
                tLObject2 = nf2Var.getMessagesController().b2(Long.valueOf(((qnb) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        jv9 jv9Var2 = this.h;
        size = jv9Var2.g.size();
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
        ?? r142222 = (il6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        ave aveVar;
        nf2 nf2Var = this.H;
        if (i != 0) {
            aveVar = ((e) nf2Var).resourceProvider;
            view = new u85(26, aveVar, this.c);
            view.setBackground(null);
        } else {
            il6 il6Var = new il6(2, 2, null, this.c, nf2Var.h1 == 0);
            il6Var.K = true;
            il6Var.setDelegate(new kf2(this));
            view = il6Var;
        }
        return new k79(view);
    }
}
