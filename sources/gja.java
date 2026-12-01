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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class gja extends tb9 {
    public int H;
    public fja I;
    public int K;
    public final /* synthetic */ jja L;
    public final Context c;
    public final eja e;
    public dja f;
    public dja h;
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

    public gja(jja jjaVar, Context context) {
        this.L = jjaVar;
        this.c = context;
        eja ejaVar = new eja(false);
        this.e = ejaVar;
        ejaVar.a = new bc9((Object) this, (byte) 11);
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            dja djaVar = this.h;
            if (djaVar != null) {
                gl.r(djaVar);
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
                zp3 zp3Var = Utilities.g;
                dja djaVar2 = new dja(this, str, i, b);
                this.f = djaVar2;
                zp3Var.d(djaVar2, 300L);
            }
            this.L.y0(false);
        }
    }

    @Override // cc9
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
        jja jjaVar = this.L;
        if (jjaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = jjaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // cc9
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
    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int z1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int z12;
        jja jjaVar = this.L;
        fl6 fl6Var = jjaVar.L1;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((ub9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        eja ejaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                yia yiaVar = (yia) arrayList.get(i3);
                j2 = yiaVar.a.id;
                str2 = yiaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) ejaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = pw2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = ejaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (z1 = gl.z1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new gq4(etb.q6, jjaVar.H0), z1, str3.length() + z1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof uz8) {
                uz8 uz8Var = (uz8) view;
                uz8Var.y(tLObject3, null, str2, null, false, false);
                uz8Var.N = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof mja) {
                    ((mja) view).c(j2, fl6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((wm3) jjaVar.v2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = pw2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User X1 = fg7.s1(jjaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = pw2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = ejaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (z12 = gl.z1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new gq4(etb.q6, jjaVar.H0), z12, str5.length() + z12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof uz8) {
            uz8 uz8Var2 = (uz8) view;
            uz8Var2.y(tLObject, tL_encryptedChat, charSequence, null, false, false);
            uz8Var2.N = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof mja) {
                ((mja) view).c(j3, fl6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        jja jjaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                utb utbVar = new utb(context, jjaVar.H0, (byte) 11);
                utbVar.setItemAnimator(null);
                utbVar.setLayoutAnimation(null);
                yr yrVar = new yr((byte) 17);
                yrVar.i1(0);
                utbVar.setLayoutManager(yrVar);
                fja fjaVar = new fja(this, context, jjaVar.a, jjaVar.H0);
                this.I = fjaVar;
                utbVar.setAdapter(fjaVar);
                utbVar.setOnItemClickListener(new l89(this, (byte) 8));
                view2 = utbVar;
            } else if (i == 3) {
                m85 m85Var = new m85(context, jjaVar.H0);
                m85Var.setTextColor(etb.f7);
                cub.h(etb.e7, jjaVar.H0, m85Var);
                m85Var.setText(ue6.M0(2131746087, null));
                view = m85Var;
            } else if (i == 4) {
                view2 = new iv8((byte) 6, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new lc9(-1, gl.M((!jjaVar.Y1 || jjaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View mjaVar = new mja(0, jjaVar.H0, context);
                mjaVar.setLayoutParams(new lc9(-1, gl.M(100.0f)));
                view = mjaVar;
            }
            view = view2;
        } else {
            uz8 uz8Var = new uz8(context, jjaVar.H0);
            uz8Var.G0 = true;
            uz8Var.n0 = true;
            view = uz8Var;
        }
        return new eb9(view);
    }
}
