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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qna extends cg9 {
    public int H;
    public pna I;
    public int K;
    public final /* synthetic */ tna L;
    public final Context c;
    public final ona e;
    public mna f;
    public mna h;
    public String n;
    public int r;
    public int s;
    public int w;
    public ArrayList d = new ArrayList();
    public int x = -1;
    public int y = -1;
    public int E = -1;
    public int F = -1;
    public int G = -1;
    public boolean J = false;

    public qna(tna tnaVar, Context context) {
        this.L = tnaVar;
        this.c = context;
        ona onaVar = new ona(false);
        this.e = onaVar;
        onaVar.a = new kx8((Object) this, (byte) 15);
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            mna mnaVar = this.h;
            if (mnaVar != null) {
                bm.r(mnaVar);
                this.h = null;
            }
            this.d.clear();
            this.e.f(null, null);
            this.e.g(null, true, true, true, true, 0L, false, 0, 0);
            f();
            this.L.y0(true);
            byte b = 0;
            if (TextUtils.isEmpty(str)) {
                this.L.C0();
                this.r = -1;
                this.J = false;
            } else {
                this.J = true;
                int i = this.r + 1;
                this.r = i;
                this.L.H1.e(true, true);
                sr3 sr3Var = Utilities.g;
                mna mnaVar2 = new mna(this, str, i, b);
                this.f = mnaVar2;
                sr3Var.c(mnaVar2, 300L);
            }
            this.L.y0(false);
        }
    }

    @Override // ig9
    public final int b() {
        this.H = 0;
        this.x = -1;
        this.y = -1;
        this.F = -1;
        this.G = -1;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        int i = this.H;
        if (!isEmpty) {
            int i2 = i + 1;
            this.H = i2;
            this.E = i;
            int size = this.e.d.size() + this.d.size() + i2;
            this.H = size;
            if (size == 1) {
                this.E = -1;
                this.H = 0;
                this.K = 0;
                return 0;
            }
            int i3 = size + 1;
            this.H = i3;
            this.G = size;
            this.K = i3;
            return i3;
        }
        this.E = i;
        this.H = i + 2;
        this.x = i + 1;
        tna tnaVar = this.L;
        if (tnaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = tnaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == this.G) {
            return 4;
        }
        if (i == this.E) {
            return 1;
        }
        if (i == this.x) {
            return 2;
        }
        if (i == this.y) {
            return 3;
        }
        return TextUtils.isEmpty(this.n) ? 0 : 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.text.SpannableStringBuilder] */
    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int B1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int B12;
        tna tnaVar = this.L;
        to6 to6Var = tnaVar.L1;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((dg9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ona onaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                hna hnaVar = (hna) arrayList.get(i3);
                j2 = hnaVar.a.id;
                str2 = hnaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) onaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = by2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = onaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (B1 = bm.B1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new es4(cyb.k6, tnaVar.H0), B1, str3.length() + B1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof g49) {
                g49 g49Var = (g49) view;
                g49Var.z(tLObject3, null, str2, null, false, false);
                g49Var.M = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof wna) {
                    ((wna) view).c(j2, to6Var.h(j2) >= 0, str4);
                    return;
                }
                return;
            }
        }
        int i4 = this.F;
        if (i4 < 0 || i < i4) {
            tLObject = null;
            charSequence = null;
            tL_encryptedChat = null;
            j3 = 0;
        } else {
            TLObject tLObject4 = ((ko3) tnaVar.v2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = by2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User X1 = lj7.s1(tnaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = by2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = onaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (B12 = bm.B1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new es4(cyb.k6, tnaVar.H0), B12, str5.length() + B12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof g49) {
            g49 g49Var2 = (g49) view;
            g49Var2.z(tLObject, tL_encryptedChat, charSequence, null, false, false);
            g49Var2.M = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof wna) {
                ((wna) view).c(j3, to6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        tna tnaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                syb sybVar = new syb(context, tnaVar.H0, (byte) 11);
                sybVar.setItemAnimator(null);
                sybVar.setLayoutAnimation(null);
                ys ysVar = new ys((byte) 17);
                ysVar.i1(0);
                sybVar.setLayoutManager(ysVar);
                pna pnaVar = new pna(this, context, tnaVar.a, tnaVar.H0);
                this.I = pnaVar;
                sybVar.setAdapter(pnaVar);
                sybVar.setOnItemClickListener(new gc9(this, (byte) 9));
                view2 = sybVar;
            } else if (i == 3) {
                ub5 ub5Var = new ub5(context, tnaVar.H0);
                ub5Var.setTextColor(cyb.Z6);
                ezb.h(cyb.Y6, tnaVar.H0, ub5Var);
                ub5Var.setText(hi6.M0(2131746012, null));
                view = ub5Var;
            } else if (i == 4) {
                view2 = new pz8((byte) 7, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new qg9(-1, bm.M((!tnaVar.Y1 || tnaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View wnaVar = new wna(0, tnaVar.H0, context);
                wnaVar.setLayoutParams(new qg9(-1, bm.M(100.0f)));
                view = wnaVar;
            }
            view = view2;
        } else {
            g49 g49Var = new g49(context, tnaVar.H0);
            g49Var.F0 = true;
            g49Var.m0 = true;
            view = g49Var;
        }
        return new nf9(view);
    }
}
