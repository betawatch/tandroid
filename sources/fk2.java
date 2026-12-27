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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fk2 extends on9 {
    public final /* synthetic */ gk2 H;
    public final Context c;
    public final pca h;
    public ek2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public dv6 e = new dv6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public fk2(gk2 gk2Var, Context context) {
        this.H = gk2Var;
        this.c = context;
        pca pcaVar = new pca(true);
        this.h = pcaVar;
        pcaVar.a = new dk2(this);
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof qw6) {
            ((qw6) view).a();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f != 1;
    }

    public final TLObject E(int i) {
        pca pcaVar = this.h;
        ArrayList arrayList = pcaVar.e;
        ArrayList arrayList2 = pcaVar.g;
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
        pca pcaVar = this.h;
        gk2 gk2Var = this.H;
        byte b = 0;
        pcaVar.g(null, gk2Var.R != 0, false, true, false, xg2.T(gk2Var.n) ? this.H.Q : 0L, false, this.H.R, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.H.b.e(true, true);
        iv3 iv3Var = Utilities.g;
        ek2 ek2Var = new ek2(this, str, b);
        this.n = ek2Var;
        iv3Var.c(ek2Var, 300L);
    }

    @Override // un9
    public final int b() {
        return this.r;
    }

    @Override // un9
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // un9
    public final void f() {
        cw cwVar;
        this.r = 0;
        pca pcaVar = this.h;
        int size = pcaVar.g.size();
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
        int size3 = pcaVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        gk2 gk2Var = this.H;
        if (gk2Var.r1 && (cwVar = gk2Var.c) != null) {
            un9 adapter = cwVar.getAdapter();
            fk2 fk2Var = gk2Var.e;
            if (adapter != fk2Var) {
                cw cwVar2 = gk2Var.c;
                cwVar2.a2 = true;
                cwVar2.b2 = false;
                cwVar2.setAdapter(fk2Var);
                gk2Var.c.setFastScrollVisible(false);
                gk2Var.c.setVerticalScrollBarEnabled(true);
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
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, qw6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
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
        int i4 = qo9Var.f;
        View view = qo9Var.a;
        gk2 gk2Var = this.H;
        if (i4 != 0) {
            if (i4 == 1) {
                kh5 kh5Var = (kh5) view;
                if (i != this.w) {
                    if (i == this.y) {
                        kh5Var.setText(oo6.M0(2131749194, null));
                        return;
                    } else {
                        if (i == this.x) {
                            kh5Var.setText(oo6.M0(2131751703, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = gk2Var.R;
                if (i5 == 0) {
                    kh5Var.setText(oo6.M0(2131752387, null));
                    return;
                }
                if (i5 == 3) {
                    kh5Var.setText(oo6.M0(2131752233, null));
                    return;
                } else if (gk2Var.s) {
                    kh5Var.setText(oo6.M0(2131752214, null));
                    return;
                } else {
                    kh5Var.setText(oo6.M0(2131752308, null));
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
                long F1 = hh7.F1(((TLRPC.ChannelParticipant) E).peer);
                if (F1 >= 0) {
                    TLRPC.User b2 = gk2Var.getMessagesController().b2(Long.valueOf(F1));
                    tLObject2 = b2;
                    if (b2 != null) {
                        str = nee.p(b2);
                        tLObject = b2;
                    }
                } else {
                    TLRPC.Chat O0 = gk2Var.getMessagesController().O0(Long.valueOf(-F1));
                    tLObject2 = O0;
                    if (O0 != null) {
                        str = xg2.K(O0, false);
                        tLObject = O0;
                    }
                }
                pca pcaVar = this.h;
                size = pcaVar.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = pcaVar.n;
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
                                        if (!z2 && str != null && (size2 = pcaVar.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = pcaVar.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                C12 = an.C1(str, str3);
                                                if (C12 != -1) {
                                                    int length = str3.length();
                                                    if (C12 == 0) {
                                                        length++;
                                                    } else {
                                                        C12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new yw4(fqd.k6, null), C12, length + C12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                lk4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            C1 = an.C1(str, str2);
                                            if (C1 != -1) {
                                                r15.setSpan(new yw4(fqd.k6, null), C1, str2.length() + C1, 33);
                                            }
                                        }
                                        ?? r14 = (qw6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = pcaVar.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    C12 = an.C1(str, str3);
                                    if (C12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    C1 = an.C1(str, str2);
                                    if (C1 != -1) {
                                    }
                                }
                                ?? r142 = (qw6) view;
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
                        ?? r1422 = (qw6) view;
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
                ?? r14222 = (qw6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof TLRPC.ChatParticipant)) {
                return;
            } else {
                tLObject2 = gk2Var.getMessagesController().b2(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        pca pcaVar2 = this.h;
        size = pcaVar2.g.size();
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
        ?? r142222 = (qw6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        bqd bqdVar;
        gk2 gk2Var = this.H;
        if (i != 0) {
            bqdVar = ((e) gk2Var).resourceProvider;
            view = new kh5(26, bqdVar, this.c);
            view.setBackground(null);
        } else {
            qw6 qw6Var = new qw6(2, 2, null, this.c, gk2Var.h1 == 0);
            qw6Var.K = true;
            qw6Var.setDelegate(new dk2(this));
            view = qw6Var;
        }
        return new zm9(view);
    }
}
