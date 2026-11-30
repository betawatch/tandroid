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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jg2 extends k99 {
    public final /* synthetic */ kg2 E;
    public final Context c;
    public final cy9 h;
    public ig2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ej6 e = new ej6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public jg2(kg2 kg2Var, Context context) {
        this.E = kg2Var;
        this.c = context;
        cy9 cy9Var = new cy9(true);
        this.h = cy9Var;
        cy9Var.a = new hg2(this);
    }

    @Override // r99
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f != 1;
    }

    public final TLObject E(int i) {
        cy9 cy9Var = this.h;
        ArrayList arrayList = cy9Var.e;
        ArrayList arrayList2 = cy9Var.g;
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
        cy9 cy9Var = this.h;
        kg2 kg2Var = this.E;
        byte b = 0;
        cy9Var.g(null, kg2Var.O != 0, false, true, false, fd2.T(kg2Var.n) ? this.E.N : 0L, false, this.E.O, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.E.b.e(true, true);
        dp3 dp3Var = Utilities.g;
        ig2 ig2Var = new ig2(this, str, b);
        this.n = ig2Var;
        dp3Var.d(ig2Var, 300L);
    }

    @Override // r99
    public final int b() {
        return this.r;
    }

    @Override // r99
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // r99
    public final void f() {
        fu fuVar;
        this.r = 0;
        cy9 cy9Var = this.h;
        int size = cy9Var.g.size();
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
        int size3 = cy9Var.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        kg2 kg2Var = this.E;
        if (kg2Var.o1 && (fuVar = kg2Var.c) != null) {
            r99 adapter = fuVar.getAdapter();
            jg2 jg2Var = kg2Var.e;
            if (adapter != jg2Var) {
                fu fuVar2 = kg2Var.c;
                fuVar2.X1 = true;
                fuVar2.Y1 = false;
                fuVar2.setAdapter(jg2Var);
                kg2Var.c.setFastScrollVisible(false);
                kg2Var.c.setVerticalScrollBarEnabled(true);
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
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, qk6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        String str;
        TLObject tLObject;
        int size;
        String str2;
        boolean z;
        CharSequence charSequence;
        boolean z2;
        int i2;
        ?? r15;
        int z1;
        int size2;
        String str3;
        int z12;
        int size3;
        int i3;
        int i4 = na9Var.f;
        View view = na9Var.a;
        kg2 kg2Var = this.E;
        if (i4 != 0) {
            if (i4 == 1) {
                m65 m65Var = (m65) view;
                if (i != this.w) {
                    if (i == this.y) {
                        m65Var.setText(sc6.M0(2131749298, null));
                        return;
                    } else {
                        if (i == this.x) {
                            m65Var.setText(sc6.M0(2131751737, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = kg2Var.O;
                if (i5 == 0) {
                    m65Var.setText(sc6.M0(2131752417, null));
                    return;
                }
                if (i5 == 3) {
                    m65Var.setText(sc6.M0(2131752266, null));
                    return;
                } else if (kg2Var.s) {
                    m65Var.setText(sc6.M0(2131752247, null));
                    return;
                } else {
                    m65Var.setText(sc6.M0(2131752341, null));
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
                long B1 = y57.B1(((TLRPC.ChannelParticipant) E).peer);
                if (B1 >= 0) {
                    TLRPC.User X1 = kg2Var.getMessagesController().X1(Long.valueOf(B1));
                    tLObject2 = X1;
                    if (X1 != null) {
                        str = cec.p(X1);
                        tLObject = X1;
                    }
                } else {
                    TLRPC.Chat M0 = kg2Var.getMessagesController().M0(Long.valueOf(-B1));
                    tLObject2 = M0;
                    if (M0 != null) {
                        str = fd2.K(M0, false);
                        tLObject = M0;
                    }
                }
                cy9 cy9Var = this.h;
                size = cy9Var.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = cy9Var.n;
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
                                        if (!z2 && str != null && (size2 = cy9Var.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = cy9Var.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                z12 = gl.z1(str, str3);
                                                if (z12 != -1) {
                                                    int length = str3.length();
                                                    if (z12 == 0) {
                                                        length++;
                                                    } else {
                                                        z12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new fp4(pqb.q6, null), z12, length + z12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                yc4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            z1 = gl.z1(str, str2);
                                            if (z1 != -1) {
                                                r15.setSpan(new fp4(pqb.q6, null), z1, str2.length() + z1, 33);
                                            }
                                        }
                                        ?? r14 = (qk6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = cy9Var.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    z12 = gl.z1(str, str3);
                                    if (z12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    z1 = gl.z1(str, str2);
                                    if (z1 != -1) {
                                    }
                                }
                                ?? r142 = (qk6) view;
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
                        ?? r1422 = (qk6) view;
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
                ?? r14222 = (qk6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof TLRPC.ChatParticipant)) {
                return;
            } else {
                tLObject2 = kg2Var.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        cy9 cy9Var2 = this.h;
        size = cy9Var2.g.size();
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
        ?? r142222 = (qk6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        kqb kqbVar;
        kg2 kg2Var = this.E;
        if (i != 0) {
            kqbVar = ((e) kg2Var).resourceProvider;
            view = new m65(26, kqbVar, this.c);
            view.setBackground(null);
        } else {
            qk6 qk6Var = new qk6(this.c, 2, 2, kg2Var.e1 == 0, null);
            qk6Var.H = true;
            qk6Var.setDelegate(new hg2(this));
            view = qk6Var;
        }
        return new v89(view);
    }
}
