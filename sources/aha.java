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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class aha extends t99 {
    public int H;
    public zga I;
    public int K;
    public final /* synthetic */ dha L;
    public final Context c;
    public final yga e;
    public xga f;
    public xga h;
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

    public aha(dha dhaVar, Context context) {
        this.L = dhaVar;
        this.c = context;
        yga ygaVar = new yga(false);
        this.e = ygaVar;
        ygaVar.a = new ha9((Object) this, (byte) 10);
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            xga xgaVar = this.h;
            if (xgaVar != null) {
                hm.r(xgaVar);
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
                aq3 aq3Var = Utilities.g;
                xga xgaVar2 = new xga(this, str, i, b);
                this.f = xgaVar2;
                aq3Var.d(xgaVar2, 300L);
            }
            this.L.E0(false);
        }
    }

    @Override // aa9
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
        dha dhaVar = this.L;
        if (dhaVar.z2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = dhaVar.z2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // aa9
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
    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int y1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int y12;
        dha dhaVar = this.L;
        zj6 zj6Var = dhaVar.P1;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((u99) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        yga ygaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                sga sgaVar = (sga) arrayList.get(i3);
                j2 = sgaVar.a.id;
                str2 = sgaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) ygaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = rw2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = ygaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (y1 = hm.y1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new kp4(brb.q6, dhaVar.J0), y1, str3.length() + y1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof rx8) {
                rx8 rx8Var = (rx8) view;
                rx8Var.z(tLObject3, null, str2, null, false, false);
                rx8Var.N = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof hha) {
                    ((hha) view).c(j2, zj6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((zm3) dhaVar.z2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = rw2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User Y1 = ye7.t1(dhaVar.a).Y1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (Y1 != null) {
                        j3 = Y1.id;
                        m = rw2.m(0, Y1.first_name, Y1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = ygaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (y12 = hm.y1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new kp4(brb.q6, dhaVar.J0), y12, str5.length() + y12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof rx8) {
            rx8 rx8Var2 = (rx8) view;
            rx8Var2.z(tLObject, tL_encryptedChat, charSequence, null, false, false);
            rx8Var2.N = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof hha) {
                ((hha) view).c(j3, zj6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        dha dhaVar = this.L;
        Context context = this.c;
        if (i == 0) {
            rx8 rx8Var = new rx8(context, dhaVar.J0);
            rx8Var.G0 = true;
            rx8Var.n0 = true;
            view = rx8Var;
        } else if (i == 2) {
            srb srbVar = new srb(context, dhaVar.J0, (byte) 11);
            srbVar.setItemAnimator(null);
            srbVar.setLayoutAnimation(null);
            zs zsVar = new zs((byte) 17);
            zsVar.i1(0);
            srbVar.setLayoutManager(zsVar);
            zga zgaVar = new zga(this, context, dhaVar.a, dhaVar.J0);
            this.I = zgaVar;
            srbVar.setAdapter(zgaVar);
            srbVar.setOnItemClickListener(new u59(this, (byte) 9));
            view = srbVar;
        } else if (i != 3) {
            byte b = 5;
            if (i == 4) {
                view = new fi9(b, context, this);
            } else if (i != 5) {
                View view2 = new View(context);
                view2.setLayoutParams(new ja9(-1, hm.L((!dhaVar.c2 || dhaVar.j2[1] == null) ? 56.0f : 109.0f)));
                view = view2;
            } else {
                View hhaVar = new hha(0, dhaVar.J0, context);
                hhaVar.setLayoutParams(new ja9(-1, hm.L(100.0f)));
                view = hhaVar;
            }
        } else {
            h75 h75Var = new h75(context, dhaVar.J0);
            h75Var.setTextColor(brb.f7);
            asb.h(brb.e7, dhaVar.J0, h75Var);
            h75Var.setText(nd6.M0(2131746065, null));
            view = h75Var;
        }
        return new e99(view);
    }
}
