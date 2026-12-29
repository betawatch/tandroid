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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uh2 extends bh9 {
    public final /* synthetic */ vh2 H;
    public final Context c;
    public final q5a h;
    public th2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public sp6 e = new sp6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public uh2(vh2 vh2Var, Context context) {
        this.H = vh2Var;
        this.c = context;
        q5a q5aVar = new q5a(true);
        this.h = q5aVar;
        q5aVar.a = new sh2(this);
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f != 1;
    }

    public final TLObject E(int i) {
        q5a q5aVar = this.h;
        ArrayList arrayList = q5aVar.e;
        ArrayList arrayList2 = q5aVar.g;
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
        q5a q5aVar = this.h;
        vh2 vh2Var = this.H;
        byte b = 0;
        q5aVar.g(null, vh2Var.R != 0, false, true, false, qe2.T(vh2Var.n) ? this.H.Q : 0L, false, this.H.R, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.H.b.e(true, true);
        js3 js3Var = Utilities.g;
        th2 th2Var = new th2(this, str, b);
        this.n = th2Var;
        js3Var.c(th2Var, 300L);
    }

    @Override // gh9
    public final int b() {
        return this.r;
    }

    @Override // gh9
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // gh9
    public final void f() {
        ov ovVar;
        this.r = 0;
        q5a q5aVar = this.h;
        int size = q5aVar.g.size();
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
        int size3 = q5aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        vh2 vh2Var = this.H;
        if (vh2Var.r1 && (ovVar = vh2Var.c) != null) {
            gh9 adapter = ovVar.getAdapter();
            uh2 uh2Var = vh2Var.e;
            if (adapter != uh2Var) {
                ov ovVar2 = vh2Var.c;
                ovVar2.a2 = true;
                ovVar2.b2 = false;
                ovVar2.setAdapter(uh2Var);
                vh2Var.c.setFastScrollVisible(false);
                vh2Var.c.setVerticalScrollBarEnabled(true);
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
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, fr6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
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
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        vh2 vh2Var = this.H;
        if (i4 != 0) {
            if (i4 == 1) {
                kd5 kd5Var = (kd5) view;
                if (i != this.w) {
                    if (i == this.y) {
                        kd5Var.setText(fj6.M0(2131749194, null));
                        return;
                    } else {
                        if (i == this.x) {
                            kd5Var.setText(fj6.M0(2131751703, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = vh2Var.R;
                if (i5 == 0) {
                    kd5Var.setText(fj6.M0(2131752387, null));
                    return;
                }
                if (i5 == 3) {
                    kd5Var.setText(fj6.M0(2131752233, null));
                    return;
                } else if (vh2Var.s) {
                    kd5Var.setText(fj6.M0(2131752214, null));
                    return;
                } else {
                    kd5Var.setText(fj6.M0(2131752308, null));
                    return;
                }
            }
            return;
        }
        TLObject E = E(i);
        boolean z3 = E instanceof k2d;
        TLObject tLObject2 = E;
        if (!z3) {
            if (E instanceof TLRPC.ChannelParticipant) {
                long G1 = dc7.G1(((TLRPC.ChannelParticipant) E).peer);
                if (G1 >= 0) {
                    k2d b2 = vh2Var.getMessagesController().b2(Long.valueOf(G1));
                    tLObject2 = b2;
                    if (b2 != null) {
                        str = faf.p(b2);
                        tLObject = b2;
                    }
                } else {
                    bxb O0 = vh2Var.getMessagesController().O0(Long.valueOf(-G1));
                    tLObject2 = O0;
                    if (O0 != null) {
                        str = qe2.K(O0, false);
                        tLObject = O0;
                    }
                }
                q5a q5aVar = this.h;
                size = q5aVar.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = q5aVar.n;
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
                                        if (!z2 && str != null && (size2 = q5aVar.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = q5aVar.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                C12 = nm.C1(str, str3);
                                                if (C12 != -1) {
                                                    int length = str3.length();
                                                    if (C12 == 0) {
                                                        length++;
                                                    } else {
                                                        C12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new bt4(yle.k6, null), C12, length + C12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                ug4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            C1 = nm.C1(str, str2);
                                            if (C1 != -1) {
                                                r15.setSpan(new bt4(yle.k6, null), C1, str2.length() + C1, 33);
                                            }
                                        }
                                        ?? r14 = (fr6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = q5aVar.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    C12 = nm.C1(str, str3);
                                    if (C12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    C1 = nm.C1(str, str2);
                                    if (C1 != -1) {
                                    }
                                }
                                ?? r142 = (fr6) view;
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
                        ?? r1422 = (fr6) view;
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
                ?? r14222 = (fr6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof TLRPC.ChatParticipant)) {
                return;
            } else {
                tLObject2 = vh2Var.getMessagesController().b2(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        q5a q5aVar2 = this.h;
        size = q5aVar2.g.size();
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
        ?? r142222 = (fr6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        ule uleVar;
        vh2 vh2Var = this.H;
        if (i != 0) {
            uleVar = ((e) vh2Var).resourceProvider;
            view = new kd5(26, uleVar, this.c);
            view.setBackground(null);
        } else {
            fr6 fr6Var = new fr6(2, 2, null, this.c, vh2Var.h1 == 0);
            fr6Var.K = true;
            fr6Var.setDelegate(new sh2(this));
            view = fr6Var;
        }
        return new mg9(view);
    }
}
