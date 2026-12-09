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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kma extends gf9 {
    public int H;
    public jma I;
    public int K;
    public final /* synthetic */ nma L;
    public final Context c;
    public final ima e;
    public gma f;
    public gma h;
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

    public kma(nma nmaVar, Context context) {
        this.L = nmaVar;
        this.c = context;
        ima imaVar = new ima(false);
        this.e = imaVar;
        imaVar.a = new wl8((Object) this, (byte) 17);
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            gma gmaVar = this.h;
            if (gmaVar != null) {
                bm.r(gmaVar);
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
                dr3 dr3Var = Utilities.g;
                gma gmaVar2 = new gma(this, str, i, b);
                this.f = gmaVar2;
                dr3Var.c(gmaVar2, 300L);
            }
            this.L.y0(false);
        }
    }

    @Override // mf9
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
        nma nmaVar = this.L;
        if (nmaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = nmaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // mf9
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
    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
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
        nma nmaVar = this.L;
        wn6 wn6Var = nmaVar.L1;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((hf9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ima imaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                bma bmaVar = (bma) arrayList.get(i3);
                j2 = bmaVar.a.id;
                str2 = bmaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) imaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = sx2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = imaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (B1 = bm.B1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new rr4(nwb.q6, nmaVar.H0), B1, str3.length() + B1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof m39) {
                m39 m39Var = (m39) view;
                m39Var.x(tLObject3, null, str2, null, false, false);
                m39Var.M = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof qma) {
                    ((qma) view).c(j2, wn6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((yn3) nmaVar.v2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = sx2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User X1 = xi7.s1(nmaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = sx2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = imaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (B12 = bm.B1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new rr4(nwb.q6, nmaVar.H0), B12, str5.length() + B12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof m39) {
            m39 m39Var2 = (m39) view;
            m39Var2.x(tLObject, tL_encryptedChat, charSequence, null, false, false);
            m39Var2.M = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof qma) {
                ((qma) view).c(j3, wn6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        nma nmaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                dxb dxbVar = new dxb(context, nmaVar.H0, (byte) 11);
                dxbVar.setItemAnimator(null);
                dxbVar.setLayoutAnimation(null);
                xs xsVar = new xs((byte) 17);
                xsVar.i1(0);
                dxbVar.setLayoutManager(xsVar);
                jma jmaVar = new jma(this, context, nmaVar.a, nmaVar.H0);
                this.I = jmaVar;
                dxbVar.setAdapter(jmaVar);
                dxbVar.setOnItemClickListener(new lb9(this, (byte) 9));
                view2 = dxbVar;
            } else if (i == 3) {
                bb5 bb5Var = new bb5(context, nmaVar.H0);
                bb5Var.setTextColor(nwb.f7);
                lxb.h(nwb.e7, nmaVar.H0, bb5Var);
                bb5Var.setText(kh6.M0(2131746036, null));
                view = bb5Var;
            } else if (i == 4) {
                view2 = new uy8((byte) 7, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new uf9(-1, bm.M((!nmaVar.Y1 || nmaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View qmaVar = new qma(0, nmaVar.H0, context);
                qmaVar.setLayoutParams(new uf9(-1, bm.M(100.0f)));
                view = qmaVar;
            }
            view = view2;
        } else {
            m39 m39Var = new m39(context, nmaVar.H0);
            m39Var.F0 = true;
            m39Var.m0 = true;
            view = m39Var;
        }
        return new re9(view);
    }
}
