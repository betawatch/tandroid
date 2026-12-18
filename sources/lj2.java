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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lj2 extends an9 {
    public final /* synthetic */ mj2 H;
    public final Context c;
    public final ica h;
    public kj2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public cu6 e = new cu6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public lj2(mj2 mj2Var, Context context) {
        this.H = mj2Var;
        this.c = context;
        ica icaVar = new ica(true);
        this.h = icaVar;
        icaVar.a = new jj2(this);
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f != 1;
    }

    public final TLObject E(int i) {
        ica icaVar = this.h;
        ArrayList arrayList = icaVar.e;
        ArrayList arrayList2 = icaVar.g;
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
        ica icaVar = this.h;
        mj2 mj2Var = this.H;
        byte b = 0;
        icaVar.g(null, mj2Var.R != 0, false, true, false, dg2.T(mj2Var.n) ? this.H.Q : 0L, false, this.H.R, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.H.b.e(true, true);
        iu3 iu3Var = Utilities.g;
        kj2 kj2Var = new kj2(this, str, b);
        this.n = kj2Var;
        iu3Var.c(kj2Var, 300L);
    }

    @Override // gn9
    public final int b() {
        return this.r;
    }

    @Override // gn9
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // gn9
    public final void f() {
        ev evVar;
        this.r = 0;
        ica icaVar = this.h;
        int size = icaVar.g.size();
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
        int size3 = icaVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        mj2 mj2Var = this.H;
        if (mj2Var.r1 && (evVar = mj2Var.c) != null) {
            gn9 adapter = evVar.getAdapter();
            lj2 lj2Var = mj2Var.e;
            if (adapter != lj2Var) {
                ev evVar2 = mj2Var.c;
                evVar2.a2 = true;
                evVar2.b2 = false;
                evVar2.setAdapter(lj2Var);
                mj2Var.c.setFastScrollVisible(false);
                mj2Var.c.setVerticalScrollBarEnabled(true);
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
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, ov6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        String str;
        TLObject tLObject;
        int size;
        String str2;
        boolean z;
        CharSequence charSequence;
        boolean z2;
        int i2;
        ?? r15;
        int B1;
        int size2;
        String str3;
        int B12;
        int size3;
        int i3;
        int i4 = co9Var.f;
        View view = co9Var.a;
        mj2 mj2Var = this.H;
        if (i4 != 0) {
            if (i4 == 1) {
                og5 og5Var = (og5) view;
                if (i != this.w) {
                    if (i == this.y) {
                        og5Var.setText(on6.M0(2131749237, null));
                        return;
                    } else {
                        if (i == this.x) {
                            og5Var.setText(on6.M0(2131751739, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = mj2Var.R;
                if (i5 == 0) {
                    og5Var.setText(on6.M0(2131752419, null));
                    return;
                }
                if (i5 == 3) {
                    og5Var.setText(on6.M0(2131752268, null));
                    return;
                } else if (mj2Var.s) {
                    og5Var.setText(on6.M0(2131752249, null));
                    return;
                } else {
                    og5Var.setText(on6.M0(2131752343, null));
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
                long C1 = ug7.C1(((TLRPC.ChannelParticipant) E).peer);
                if (C1 >= 0) {
                    TLRPC.User X1 = mj2Var.getMessagesController().X1(Long.valueOf(C1));
                    tLObject2 = X1;
                    if (X1 != null) {
                        str = muc.p(X1);
                        tLObject = X1;
                    }
                } else {
                    TLRPC.Chat M0 = mj2Var.getMessagesController().M0(Long.valueOf(-C1));
                    tLObject2 = M0;
                    if (M0 != null) {
                        str = dg2.K(M0, false);
                        tLObject = M0;
                    }
                }
                ica icaVar = this.h;
                size = icaVar.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = icaVar.n;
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
                                        if (!z2 && str != null && (size2 = icaVar.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = icaVar.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                B12 = cm.B1(str, str3);
                                                if (B12 != -1) {
                                                    int length = str3.length();
                                                    if (B12 == 0) {
                                                        length++;
                                                    } else {
                                                        B12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new bw4(j6c.k6, null), B12, length + B12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            B1 = cm.B1(str, str2);
                                            if (B1 != -1) {
                                                r15.setSpan(new bw4(j6c.k6, null), B1, str2.length() + B1, 33);
                                            }
                                        }
                                        ?? r14 = (ov6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = icaVar.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    B12 = cm.B1(str, str3);
                                    if (B12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    B1 = cm.B1(str, str2);
                                    if (B1 != -1) {
                                    }
                                }
                                ?? r142 = (ov6) view;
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
                        ?? r1422 = (ov6) view;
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
                ?? r14222 = (ov6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof TLRPC.ChatParticipant)) {
                return;
            } else {
                tLObject2 = mj2Var.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        ica icaVar2 = this.h;
        size = icaVar2.g.size();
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
        ?? r142222 = (ov6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        f6c f6cVar;
        mj2 mj2Var = this.H;
        if (i != 0) {
            f6cVar = ((e) mj2Var).resourceProvider;
            view = new og5(26, f6cVar, this.c);
            view.setBackground(null);
        } else {
            ov6 ov6Var = new ov6(this.c, 2, 2, mj2Var.h1 == 0, null);
            ov6Var.K = true;
            ov6Var.setDelegate(new jj2(this));
            view = ov6Var;
        }
        return new lm9(view);
    }
}
