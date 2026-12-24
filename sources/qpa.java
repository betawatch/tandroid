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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qpa extends ai9 {
    public int H;
    public ppa I;
    public int K;
    public final /* synthetic */ tpa L;
    public final Context c;
    public final opa e;
    public npa f;
    public npa h;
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

    public qpa(tpa tpaVar, Context context) {
        this.L = tpaVar;
        this.c = context;
        opa opaVar = new opa(false);
        this.e = opaVar;
        opaVar.a = new wh8((Object) this, (byte) 17);
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            npa npaVar = this.h;
            if (npaVar != null) {
                bm.r(npaVar);
                this.h = null;
            }
            this.d.clear();
            this.e.f(null, null);
            this.e.g(null, true, true, true, true, 0L, false, 0, 0);
            f();
            this.L.z0(true);
            byte b = 0;
            if (TextUtils.isEmpty(str)) {
                this.L.D0();
                this.r = -1;
                this.J = false;
            } else {
                this.J = true;
                int i = this.r + 1;
                this.r = i;
                this.L.H1.e(true, true);
                wr3 wr3Var = Utilities.g;
                npa npaVar2 = new npa(this, str, i, b);
                this.f = npaVar2;
                wr3Var.c(npaVar2, 300L);
            }
            this.L.z0(false);
        }
    }

    @Override // gi9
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
        tpa tpaVar = this.L;
        if (tpaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = tpaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // gi9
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
    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int C1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int C12;
        tpa tpaVar = this.L;
        kp6 kp6Var = tpaVar.L1;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((bi9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        opa opaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                ipa ipaVar = (ipa) arrayList.get(i3);
                j2 = ipaVar.a.id;
                str2 = ipaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) opaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = yx2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = opaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (C1 = bm.C1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new fs4(p0c.k6, tpaVar.H0), C1, str3.length() + C1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof d69) {
                d69 d69Var = (d69) view;
                d69Var.x(tLObject3, null, str2, null, false, false);
                d69Var.M = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof wpa) {
                    ((wpa) view).c(j2, kp6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((lo3) tpaVar.v2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = yx2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User Z1 = pk7.u1(tpaVar.a).Z1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (Z1 != null) {
                        j3 = Z1.id;
                        m = yx2.m(0, Z1.first_name, Z1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = opaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (C12 = bm.C1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new fs4(p0c.k6, tpaVar.H0), C12, str5.length() + C12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof d69) {
            d69 d69Var2 = (d69) view;
            d69Var2.x(tLObject, tL_encryptedChat, charSequence, null, false, false);
            d69Var2.M = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof wpa) {
                ((wpa) view).c(j3, kp6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        tpa tpaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                f1c f1cVar = new f1c(context, tpaVar.H0, (byte) 11);
                f1cVar.setItemAnimator(null);
                f1cVar.setLayoutAnimation(null);
                ys ysVar = new ys((byte) 17);
                ysVar.i1(0);
                f1cVar.setLayoutManager(ysVar);
                ppa ppaVar = new ppa(this, context, tpaVar.a, tpaVar.H0);
                this.I = ppaVar;
                f1cVar.setAdapter(ppaVar);
                f1cVar.setOnItemClickListener(new fe9(this, (byte) 9));
                view2 = f1cVar;
            } else if (i == 3) {
                ec5 ec5Var = new ec5(context, tpaVar.H0);
                ec5Var.setTextColor(p0c.Z6);
                r1c.h(p0c.Y6, tpaVar.H0, ec5Var);
                ec5Var.setText(wi6.M0(2131745962, null));
                view = ec5Var;
            } else if (i == 4) {
                view2 = new g19((byte) 7, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new oi9(-1, bm.M((!tpaVar.Y1 || tpaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View wpaVar = new wpa(0, tpaVar.H0, context);
                wpaVar.setLayoutParams(new oi9(-1, bm.M(100.0f)));
                view = wpaVar;
            }
            view = view2;
        } else {
            d69 d69Var = new d69(context, tpaVar.H0);
            d69Var.F0 = true;
            d69Var.m0 = true;
            view = d69Var;
        }
        return new lh9(view);
    }
}
