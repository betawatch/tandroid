// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rja extends oa {
    public final bqd d;
    public final Context e;
    public pn9 f;
    public ArrayList n;
    public boolean s;
    public kh5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public rja(bqd bqdVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = bqdVar;
        sw9 sw9Var = new sw9(this, (byte) 5);
        ms7 b0 = ms7.b0(aee.w0);
        b0.a.b(new y20(b0, sw9Var, (byte) 11));
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = wp7.w1(aee.w0).P0(chat.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        ArrayList arrayList = this.n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        g(this.n.size() - 1);
    }

    @Override // un9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // un9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((qja) arrayList.get(i)).a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        qja qjaVar = (qja) arrayList.get(i);
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            jka jkaVar = (jka) view;
            qjaVar.getClass();
            TLRPC.User user = qjaVar.c;
            if (user != null) {
                jkaVar.setUser(user);
                String str = qjaVar.g;
                if (str != null) {
                    jkaVar.setSubtitle(str);
                    hrd.W(jkaVar.e, fqd.l5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = qjaVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        jkaVar.setUser(aee.h(aee.w0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        jkaVar.setUser(wp7.w1(aee.w0).b2(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(inputPeer.chat_id));
                        jkaVar.h(F(O0), O0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat O02 = wp7.w1(aee.w0).O0(Long.valueOf(inputPeer.channel_id));
                        jkaVar.h(F(O02), O02);
                    }
                }
            }
            jkaVar.c(qjaVar.j, false);
            jkaVar.i(false, 1.0f);
            int i5 = i + 1;
            jkaVar.setDivider(i5 >= this.n.size() || ((qja) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((qja) this.n.get(i5)).a == 7) {
                jkaVar.setDivider(false);
            }
            jkaVar.setOptions(qjaVar.m);
            qee qeeVar = qjaVar.n;
            qee qeeVar2 = qjaVar.o;
            ImageView imageView = jkaVar.J;
            ImageView imageView2 = jkaVar.H;
            boolean z2 = qeeVar != null;
            jkaVar.y = z2;
            imageView2.setVisibility((z2 && jkaVar.K) ? 0 : 8);
            imageView2.setOnClickListener(qeeVar);
            z = qeeVar2 != null;
            jkaVar.I = z;
            if (z && jkaVar.K) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(qeeVar2);
            jkaVar.g(this.H, false);
            return;
        }
        if (i3 == 6) {
            aka akaVar = (aka) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((qja) this.n.get(i2)).a != 7;
            akaVar.w = qjaVar.e;
            akaVar.f();
            akaVar.setDivider(z);
            akaVar.c(qjaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = qjaVar.k;
            if (i6 < 0) {
                i6 = (int) (an.q.y * 0.3f);
            }
            view.setLayoutParams(new co9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((cka) view).setLetter(qjaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((ilb) view).b.getImageReceiver().v0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                ymd ymdVar = (ymd) view;
                ymdVar.g(fqd.p6, fqd.o6);
                ymdVar.o(qjaVar.i, qjaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == qjaVar.p) {
                        return;
                    }
                    an.F2(qjaVar.p);
                    frameLayout.addView(qjaVar.p, hyg.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        kh5 kh5Var = (kh5) view;
        if (TextUtils.equals(kh5Var.getText(), qjaVar.f)) {
            String str2 = qjaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            kh5Var.a(str2, qjaVar.l);
        } else {
            kh5Var.setText(o24.q(qjaVar.f, kh5Var.getTextView(), null));
            if (!TextUtils.isEmpty(qjaVar.g)) {
                String str3 = qjaVar.g;
                kkd kkdVar = qjaVar.l;
                mk mkVar = kh5Var.b;
                mkVar.c(str3, false, true);
                mkVar.setOnClickListener(kkdVar);
                mkVar.setVisibility(0);
            }
        }
        this.w = kh5Var;
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View kh5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new jka(this.e, this.x, this.y, this.d, this.s);
        } else {
            bqd bqdVar = this.d;
            if (i == 5) {
                ilb ilbVar = new ilb(context, null, 1, bqdVar);
                ilbVar.d.setText(oo6.M0(2131747736, null));
                ilbVar.e.setText(oo6.M0(2131745369, null));
                ilbVar.a.setTranslationY(an.M(24.0f));
                view = ilbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    kh5Var = new cka(context, bqdVar);
                    kh5Var.setTag(-33024);
                    if (z) {
                        kh5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    kh5Var = new aka(context, bqdVar);
                    kh5Var.setTag(-33024);
                    if (z) {
                        kh5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    kh5Var = new kh5(context, bqdVar);
                    kh5Var.setTag(-33024);
                    if (z) {
                        kh5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    ymd ymdVar = new ymd(context, bqdVar);
                    ymdVar.n = (byte) 16;
                    ymdVar.y = 19;
                    view = ymdVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = kh5Var;
            }
        }
        return new zm9(view);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof jka) {
            ((jka) view).g(this.H, false);
        }
    }
}
