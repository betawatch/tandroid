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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rna extends dg9 {
    public int H;
    public qna I;
    public int K;
    public final /* synthetic */ una L;
    public final Context c;
    public final pna e;
    public nna f;
    public nna h;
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

    public rna(una unaVar, Context context) {
        this.L = unaVar;
        this.c = context;
        pna pnaVar = new pna(false);
        this.e = pnaVar;
        pnaVar.a = new lx8((Object) this, (byte) 15);
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            nna nnaVar = this.h;
            if (nnaVar != null) {
                bm.r(nnaVar);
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
                tr3 tr3Var = Utilities.g;
                nna nnaVar2 = new nna(this, str, i, b);
                this.f = nnaVar2;
                tr3Var.c(nnaVar2, 300L);
            }
            this.L.y0(false);
        }
    }

    @Override // jg9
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
        una unaVar = this.L;
        if (unaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = unaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // jg9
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
    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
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
        una unaVar = this.L;
        uo6 uo6Var = unaVar.L1;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((eg9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        pna pnaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                ina inaVar = (ina) arrayList.get(i3);
                j2 = inaVar.a.id;
                str2 = inaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) pnaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = by2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = pnaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (B1 = bm.B1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new fs4(eyb.k6, unaVar.H0), B1, str3.length() + B1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof h49) {
                h49 h49Var = (h49) view;
                h49Var.z(tLObject3, null, str2, null, false, false);
                h49Var.M = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof xna) {
                    ((xna) view).c(j2, uo6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((ko3) unaVar.v2.get(i - i4)).a;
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
                    TLRPC.User X1 = mj7.s1(unaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = by2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = pnaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (B12 = bm.B1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new fs4(eyb.k6, unaVar.H0), B12, str5.length() + B12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof h49) {
            h49 h49Var2 = (h49) view;
            h49Var2.z(tLObject, tL_encryptedChat, charSequence, null, false, false);
            h49Var2.M = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof xna) {
                ((xna) view).c(j3, uo6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        una unaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                uyb uybVar = new uyb(context, unaVar.H0, (byte) 11);
                uybVar.setItemAnimator(null);
                uybVar.setLayoutAnimation(null);
                ys ysVar = new ys((byte) 17);
                ysVar.i1(0);
                uybVar.setLayoutManager(ysVar);
                qna qnaVar = new qna(this, context, unaVar.a, unaVar.H0);
                this.I = qnaVar;
                uybVar.setAdapter(qnaVar);
                uybVar.setOnItemClickListener(new hc9(this, (byte) 9));
                view2 = uybVar;
            } else if (i == 3) {
                vb5 vb5Var = new vb5(context, unaVar.H0);
                vb5Var.setTextColor(eyb.Z6);
                gzb.h(eyb.Y6, unaVar.H0, vb5Var);
                vb5Var.setText(ii6.M0(2131746012, null));
                view = vb5Var;
            } else if (i == 4) {
                view2 = new qz8((byte) 7, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new rg9(-1, bm.M((!unaVar.Y1 || unaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View xnaVar = new xna(0, unaVar.H0, context);
                xnaVar.setLayoutParams(new rg9(-1, bm.M(100.0f)));
                view = xnaVar;
            }
            view = view2;
        } else {
            h49 h49Var = new h49(context, unaVar.H0);
            h49Var.F0 = true;
            h49Var.m0 = true;
            view = h49Var;
        }
        return new of9(view);
    }
}
