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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class aia extends qa9 {
    public int H;
    public zha I;
    public int K;
    public final /* synthetic */ dia L;
    public final Context c;
    public final yha e;
    public xha f;
    public xha h;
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

    public aia(dia diaVar, Context context) {
        this.L = diaVar;
        this.c = context;
        yha yhaVar = new yha(false);
        this.e = yhaVar;
        yhaVar.a = new eb9((Object) this, (byte) 10);
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            xha xhaVar = this.h;
            if (xhaVar != null) {
                hl.r(xhaVar);
                this.h = null;
            }
            this.d.clear();
            this.e.f(null, null);
            this.e.g(null, true, true, true, true, 0L, false, 0, 0);
            f();
            this.L.E0(true);
            byte b = 0;
            if (TextUtils.isEmpty(str)) {
                this.L.I0();
                this.r = -1;
                this.J = false;
            } else {
                this.J = true;
                int i = this.r + 1;
                this.r = i;
                this.L.L1.e(true, true);
                gp3 gp3Var = Utilities.g;
                xha xhaVar2 = new xha(this, str, i, b);
                this.f = xhaVar2;
                gp3Var.d(xhaVar2, 300L);
            }
            this.L.E0(false);
        }
    }

    @Override // xa9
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
        dia diaVar = this.L;
        if (diaVar.z2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = diaVar.z2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // xa9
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
    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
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
        dia diaVar = this.L;
        ik6 ik6Var = diaVar.P1;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((ra9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        yha yhaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                sha shaVar = (sha) arrayList.get(i3);
                j2 = shaVar.a.id;
                str2 = shaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) yhaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = wv2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = yhaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (z1 = hl.z1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new kp4(xrb.q6, diaVar.J0), z1, str3.length() + z1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof qy8) {
                qy8 qy8Var = (qy8) view;
                qy8Var.z(tLObject3, null, str2, null, false, false);
                qy8Var.N = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof gia) {
                    ((gia) view).c(j2, ik6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((em3) diaVar.z2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = wv2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User X1 = ef7.s1(diaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = wv2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = yhaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (z12 = hl.z1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new kp4(xrb.q6, diaVar.J0), z12, str5.length() + z12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof qy8) {
            qy8 qy8Var2 = (qy8) view;
            qy8Var2.z(tLObject, tL_encryptedChat, charSequence, null, false, false);
            qy8Var2.N = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof gia) {
                ((gia) view).c(j3, ik6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        dia diaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                nsb nsbVar = new nsb(context, diaVar.J0, (byte) 11);
                nsbVar.setItemAnimator(null);
                nsbVar.setLayoutAnimation(null);
                zr zrVar = new zr((byte) 17);
                zrVar.i1(0);
                nsbVar.setLayoutManager(zrVar);
                zha zhaVar = new zha(this, context, diaVar.a, diaVar.J0);
                this.I = zhaVar;
                nsbVar.setAdapter(zhaVar);
                nsbVar.setOnItemClickListener(new h79(this, (byte) 8));
                view2 = nsbVar;
            } else if (i == 3) {
                p75 p75Var = new p75(context, diaVar.J0);
                p75Var.setTextColor(xrb.f7);
                vsb.h(xrb.e7, diaVar.J0, p75Var);
                p75Var.setText(xd6.M0(2131746089, null));
                view = p75Var;
            } else if (i == 4) {
                view2 = new eu8((byte) 6, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new gb9(-1, hl.M((!diaVar.c2 || diaVar.j2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View giaVar = new gia(0, diaVar.J0, context);
                giaVar.setLayoutParams(new gb9(-1, hl.M(100.0f)));
                view = giaVar;
            }
            view = view2;
        } else {
            qy8 qy8Var = new qy8(context, diaVar.J0);
            qy8Var.G0 = true;
            qy8Var.n0 = true;
            view = qy8Var;
        }
        return new ba9(view);
    }
}
