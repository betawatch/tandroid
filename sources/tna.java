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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tna extends fg9 {
    public int H;
    public sna I;
    public int K;
    public final /* synthetic */ wna L;
    public final Context c;
    public final rna e;
    public pna f;
    public pna h;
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

    public tna(wna wnaVar, Context context) {
        this.L = wnaVar;
        this.c = context;
        rna rnaVar = new rna(false);
        this.e = rnaVar;
        rnaVar.a = new nx8((Object) this, (byte) 15);
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            pna pnaVar = this.h;
            if (pnaVar != null) {
                bm.r(pnaVar);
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
                pna pnaVar2 = new pna(this, str, i, b);
                this.f = pnaVar2;
                tr3Var.c(pnaVar2, 300L);
            }
            this.L.y0(false);
        }
    }

    @Override // lg9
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
        wna wnaVar = this.L;
        if (wnaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = wnaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // lg9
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
    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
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
        wna wnaVar = this.L;
        wo6 wo6Var = wnaVar.L1;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((gg9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        rna rnaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                kna knaVar = (kna) arrayList.get(i3);
                j2 = knaVar.a.id;
                str2 = knaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) rnaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = by2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = rnaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (B1 = bm.B1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new fs4(gyb.k6, wnaVar.H0), B1, str3.length() + B1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof k49) {
                k49 k49Var = (k49) view;
                k49Var.z(tLObject3, null, str2, null, false, false);
                k49Var.M = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof zna) {
                    ((zna) view).c(j2, wo6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((ko3) wnaVar.v2.get(i - i4)).a;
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
                    TLRPC.User X1 = oj7.s1(wnaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = by2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = rnaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (B12 = bm.B1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new fs4(gyb.k6, wnaVar.H0), B12, str5.length() + B12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof k49) {
            k49 k49Var2 = (k49) view;
            k49Var2.z(tLObject, tL_encryptedChat, charSequence, null, false, false);
            k49Var2.M = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof zna) {
                ((zna) view).c(j3, wo6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        wna wnaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                wyb wybVar = new wyb(context, wnaVar.H0, (byte) 11);
                wybVar.setItemAnimator(null);
                wybVar.setLayoutAnimation(null);
                ys ysVar = new ys((byte) 17);
                ysVar.i1(0);
                wybVar.setLayoutManager(ysVar);
                sna snaVar = new sna(this, context, wnaVar.a, wnaVar.H0);
                this.I = snaVar;
                wybVar.setAdapter(snaVar);
                wybVar.setOnItemClickListener(new jc9(this, (byte) 9));
                view2 = wybVar;
            } else if (i == 3) {
                yb5 yb5Var = new yb5(context, wnaVar.H0);
                yb5Var.setTextColor(gyb.Z6);
                izb.h(gyb.Y6, wnaVar.H0, yb5Var);
                yb5Var.setText(ki6.M0(2131746012, null));
                view = yb5Var;
            } else if (i == 4) {
                view2 = new sz8((byte) 7, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new tg9(-1, bm.M((!wnaVar.Y1 || wnaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View znaVar = new zna(0, wnaVar.H0, context);
                znaVar.setLayoutParams(new tg9(-1, bm.M(100.0f)));
                view = znaVar;
            }
            view = view2;
        } else {
            k49 k49Var = new k49(context, wnaVar.H0);
            k49Var.F0 = true;
            k49Var.m0 = true;
            view = k49Var;
        }
        return new qf9(view);
    }
}
