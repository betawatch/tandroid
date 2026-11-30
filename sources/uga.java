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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uga extends k99 {
    public int H;
    public tga I;
    public int K;
    public final /* synthetic */ xga L;
    public final Context c;
    public final sga e;
    public rga f;
    public rga h;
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

    public uga(xga xgaVar, Context context) {
        this.L = xgaVar;
        this.c = context;
        sga sgaVar = new sga(false);
        this.e = sgaVar;
        sgaVar.a = new r29((Object) this, (byte) 12);
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            rga rgaVar = this.h;
            if (rgaVar != null) {
                gl.r(rgaVar);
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
                dp3 dp3Var = Utilities.g;
                rga rgaVar2 = new rga(this, str, i, b);
                this.f = rgaVar2;
                dp3Var.d(rgaVar2, 300L);
            }
            this.L.E0(false);
        }
    }

    @Override // r99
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
        xga xgaVar = this.L;
        if (xgaVar.z2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = xgaVar.z2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // r99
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
    @Override // r99
    public final void t(na9 na9Var, int i) {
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
        xga xgaVar = this.L;
        ej6 ej6Var = xgaVar.P1;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((l99) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        sga sgaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                mga mgaVar = (mga) arrayList.get(i3);
                j2 = mgaVar.a.id;
                str2 = mgaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) sgaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = uv2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = sgaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (z1 = gl.z1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new fp4(pqb.q6, xgaVar.J0), z1, str3.length() + z1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof hx8) {
                hx8 hx8Var = (hx8) view;
                hx8Var.C(tLObject3, null, str2, null, false, false);
                hx8Var.N = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof aha) {
                    ((aha) view).c(j2, ej6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((cm3) xgaVar.z2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = uv2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User X1 = ce7.s1(xgaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = uv2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = sgaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (z12 = gl.z1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new fp4(pqb.q6, xgaVar.J0), z12, str5.length() + z12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof hx8) {
            hx8 hx8Var2 = (hx8) view;
            hx8Var2.C(tLObject, tL_encryptedChat, charSequence, null, false, false);
            hx8Var2.N = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof aha) {
                ((aha) view).c(j3, ej6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        xga xgaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                frb frbVar = new frb(context, xgaVar.J0, (byte) 11);
                frbVar.setItemAnimator(null);
                frbVar.setLayoutAnimation(null);
                zr zrVar = new zr((byte) 17);
                zrVar.i1(0);
                frbVar.setLayoutManager(zrVar);
                tga tgaVar = new tga(this, context, xgaVar.a, xgaVar.J0);
                this.I = tgaVar;
                frbVar.setAdapter(tgaVar);
                frbVar.setOnItemClickListener(new b69(this, (byte) 8));
                view2 = frbVar;
            } else if (i == 3) {
                m65 m65Var = new m65(context, xgaVar.J0);
                m65Var.setTextColor(pqb.f7);
                nrb.h(pqb.e7, xgaVar.J0, m65Var);
                m65Var.setText(sc6.M0(2131746089, null));
                view = m65Var;
            } else if (i == 4) {
                view2 = new vs8((byte) 6, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new z99(-1, gl.M((!xgaVar.c2 || xgaVar.j2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View ahaVar = new aha(0, xgaVar.J0, context);
                ahaVar.setLayoutParams(new z99(-1, gl.M(100.0f)));
                view = ahaVar;
            }
            view = view2;
        } else {
            hx8 hx8Var = new hx8(context, xgaVar.J0);
            hx8Var.G0 = true;
            hx8Var.n0 = true;
            view = hx8Var;
        }
        return new v89(view);
    }
}
