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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cla extends sd9 {
    public int H;
    public bla I;
    public int K;
    public final /* synthetic */ fla L;
    public final Context c;
    public final ala e;
    public zka f;
    public zka h;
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

    public cla(fla flaVar, Context context) {
        this.L = flaVar;
        this.c = context;
        ala alaVar = new ala(false);
        this.e = alaVar;
        alaVar.a = new e59((Object) this, (byte) 13);
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            zka zkaVar = this.h;
            if (zkaVar != null) {
                pl.r(zkaVar);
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
                vq3 vq3Var = Utilities.g;
                zka zkaVar2 = new zka(this, str, i, b);
                this.f = zkaVar2;
                vq3Var.c(zkaVar2, 300L);
            }
            this.L.y0(false);
        }
    }

    @Override // yd9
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
        fla flaVar = this.L;
        if (flaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = flaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // yd9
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
    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int A1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int A12;
        fla flaVar = this.L;
        lm6 lm6Var = flaVar.L1;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((td9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ala alaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                uka ukaVar = (uka) arrayList.get(i3);
                j2 = ukaVar.a.id;
                str2 = ukaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) alaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = ix2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = alaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (A1 = pl.A1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new jr4(lvb.q6, flaVar.H0), A1, str3.length() + A1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof t19) {
                t19 t19Var = (t19) view;
                t19Var.x(tLObject3, null, str2, null, false, false);
                t19Var.N = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof ila) {
                    ((ila) view).c(j2, lm6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((pn3) flaVar.v2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = ix2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User X1 = kh7.s1(flaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = ix2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = alaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (A12 = pl.A1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new jr4(lvb.q6, flaVar.H0), A12, str5.length() + A12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof t19) {
            t19 t19Var2 = (t19) view;
            t19Var2.x(tLObject, tL_encryptedChat, charSequence, null, false, false);
            t19Var2.N = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof ila) {
                ((ila) view).c(j3, lm6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        fla flaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                bwb bwbVar = new bwb(context, flaVar.H0, (byte) 11);
                bwbVar.setItemAnimator(null);
                bwbVar.setLayoutAnimation(null);
                ms msVar = new ms((byte) 17);
                msVar.i1(0);
                bwbVar.setLayoutManager(msVar);
                bla blaVar = new bla(this, context, flaVar.a, flaVar.H0);
                this.I = blaVar;
                bwbVar.setAdapter(blaVar);
                bwbVar.setOnItemClickListener(new la9(this, (byte) 8));
                view2 = bwbVar;
            } else if (i == 3) {
                q95 q95Var = new q95(context, flaVar.H0);
                q95Var.setTextColor(lvb.f7);
                jwb.h(lvb.e7, flaVar.H0, q95Var);
                q95Var.setText(ag6.M0(2131746044, null));
                view = q95Var;
            } else if (i == 4) {
                view2 = new fx8((byte) 6, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new ge9(-1, pl.M((!flaVar.Y1 || flaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View ilaVar = new ila(0, flaVar.H0, context);
                ilaVar.setLayoutParams(new ge9(-1, pl.M(100.0f)));
                view = ilaVar;
            }
            view = view2;
        } else {
            t19 t19Var = new t19(context, flaVar.H0);
            t19Var.G0 = true;
            t19Var.n0 = true;
            view = t19Var;
        }
        return new dd9(view);
    }
}
