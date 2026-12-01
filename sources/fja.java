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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fja extends sb9 {
    public int H;
    public eja I;
    public int K;
    public final /* synthetic */ ija L;
    public final Context c;
    public final dja e;
    public cja f;
    public cja h;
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

    public fja(ija ijaVar, Context context) {
        this.L = ijaVar;
        this.c = context;
        dja djaVar = new dja(false);
        this.e = djaVar;
        djaVar.a = new ac9((Object) this, (byte) 11);
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            cja cjaVar = this.h;
            if (cjaVar != null) {
                gl.r(cjaVar);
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
                aq3 aq3Var = Utilities.g;
                cja cjaVar2 = new cja(this, str, i, b);
                this.f = cjaVar2;
                aq3Var.d(cjaVar2, 300L);
            }
            this.L.y0(false);
        }
    }

    @Override // bc9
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
        ija ijaVar = this.L;
        if (ijaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = ijaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // bc9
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
    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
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
        ija ijaVar = this.L;
        gl6 gl6Var = ijaVar.L1;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((tb9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        dja djaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                xia xiaVar = (xia) arrayList.get(i3);
                j2 = xiaVar.a.id;
                str2 = xiaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) djaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = pw2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = djaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (z1 = gl.z1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new hq4(ctb.q6, ijaVar.H0), z1, str3.length() + z1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof tz8) {
                tz8 tz8Var = (tz8) view;
                tz8Var.y(tLObject3, null, str2, null, false, false);
                tz8Var.N = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof lja) {
                    ((lja) view).c(j2, gl6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((xm3) ijaVar.v2.get(i - i4)).a;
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
                    TLRPC.User X1 = fg7.s1(ijaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = pw2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = djaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (z12 = gl.z1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new hq4(ctb.q6, ijaVar.H0), z12, str5.length() + z12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof tz8) {
            tz8 tz8Var2 = (tz8) view;
            tz8Var2.y(tLObject, tL_encryptedChat, charSequence, null, false, false);
            tz8Var2.N = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof lja) {
                ((lja) view).c(j3, gl6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        ija ijaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                stb stbVar = new stb(context, ijaVar.H0, (byte) 11);
                stbVar.setItemAnimator(null);
                stbVar.setLayoutAnimation(null);
                yr yrVar = new yr((byte) 17);
                yrVar.i1(0);
                stbVar.setLayoutManager(yrVar);
                eja ejaVar = new eja(this, context, ijaVar.a, ijaVar.H0);
                this.I = ejaVar;
                stbVar.setAdapter(ejaVar);
                stbVar.setOnItemClickListener(new k89(this, (byte) 8));
                view2 = stbVar;
            } else if (i == 3) {
                n85 n85Var = new n85(context, ijaVar.H0);
                n85Var.setTextColor(ctb.f7);
                aub.h(ctb.e7, ijaVar.H0, n85Var);
                n85Var.setText(ve6.M0(2131746089, null));
                view = n85Var;
            } else if (i == 4) {
                view2 = new hv8((byte) 6, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new kc9(-1, gl.M((!ijaVar.Y1 || ijaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View ljaVar = new lja(0, ijaVar.H0, context);
                ljaVar.setLayoutParams(new kc9(-1, gl.M(100.0f)));
                view = ljaVar;
            }
            view = view2;
        } else {
            tz8 tz8Var = new tz8(context, ijaVar.H0);
            tz8Var.G0 = true;
            tz8Var.n0 = true;
            view = tz8Var;
        }
        return new db9(view);
    }
}
