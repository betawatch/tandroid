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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ska extends oa {
    public final krd d;
    public final Context e;
    public oo9 f;
    public ArrayList n;
    public boolean s;
    public mh5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public ska(krd krdVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = krdVar;
        rx9 rx9Var = new rx9(this, (byte) 5);
        at7 b0 = at7.b0(mfe.w0);
        b0.a.b(new y20(b0, rx9Var, (byte) 11));
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = kq7.w1(mfe.w0).P0(chat.id);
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

    @Override // to9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // to9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((rka) arrayList.get(i)).a;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        rka rkaVar = (rka) arrayList.get(i);
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            jla jlaVar = (jla) view;
            rkaVar.getClass();
            TLRPC.User user = rkaVar.c;
            if (user != null) {
                jlaVar.setUser(user);
                String str = rkaVar.g;
                if (str != null) {
                    jlaVar.setSubtitle(str);
                    qsd.W(jlaVar.e, ord.l5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = rkaVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        jlaVar.setUser(mfe.h(mfe.w0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        jlaVar.setUser(kq7.w1(mfe.w0).b2(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(inputPeer.chat_id));
                        jlaVar.h(F(O0), O0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat O02 = kq7.w1(mfe.w0).O0(Long.valueOf(inputPeer.channel_id));
                        jlaVar.h(F(O02), O02);
                    }
                }
            }
            jlaVar.c(rkaVar.j, false);
            jlaVar.i(false, 1.0f);
            int i5 = i + 1;
            jlaVar.setDivider(i5 >= this.n.size() || ((rka) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((rka) this.n.get(i5)).a == 7) {
                jlaVar.setDivider(false);
            }
            jlaVar.setOptions(rkaVar.m);
            cge cgeVar = rkaVar.n;
            cge cgeVar2 = rkaVar.o;
            ImageView imageView = jlaVar.J;
            ImageView imageView2 = jlaVar.H;
            boolean z2 = cgeVar != null;
            jlaVar.y = z2;
            imageView2.setVisibility((z2 && jlaVar.K) ? 0 : 8);
            imageView2.setOnClickListener(cgeVar);
            z = cgeVar2 != null;
            jlaVar.I = z;
            if (z && jlaVar.K) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(cgeVar2);
            jlaVar.g(this.H, false);
            return;
        }
        if (i3 == 6) {
            ala alaVar = (ala) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((rka) this.n.get(i2)).a != 7;
            alaVar.w = rkaVar.e;
            alaVar.f();
            alaVar.setDivider(z);
            alaVar.c(rkaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = rkaVar.k;
            if (i6 < 0) {
                i6 = (int) (an.q.y * 0.3f);
            }
            view.setLayoutParams(new bp9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((cla) view).setLetter(rkaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((hmb) view).b.getImageReceiver().v0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                hod hodVar = (hod) view;
                hodVar.g(ord.p6, ord.o6);
                hodVar.o(rkaVar.i, rkaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == rkaVar.p) {
                        return;
                    }
                    an.F2(rkaVar.p);
                    frameLayout.addView(rkaVar.p, tzg.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        mh5 mh5Var = (mh5) view;
        if (TextUtils.equals(mh5Var.getText(), rkaVar.f)) {
            String str2 = rkaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            mh5Var.a(str2, rkaVar.l);
        } else {
            mh5Var.setText(p24.q(rkaVar.f, mh5Var.getTextView(), null));
            if (!TextUtils.isEmpty(rkaVar.g)) {
                String str3 = rkaVar.g;
                tld tldVar = rkaVar.l;
                mk mkVar = mh5Var.b;
                mkVar.c(str3, false, true);
                mkVar.setOnClickListener(tldVar);
                mkVar.setVisibility(0);
            }
        }
        this.w = mh5Var;
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View mh5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new jla(this.e, this.x, this.y, this.d, this.s);
        } else {
            krd krdVar = this.d;
            if (i == 5) {
                hmb hmbVar = new hmb(context, null, 1, krdVar);
                hmbVar.d.setText(qo6.M0(2131747736, null));
                hmbVar.e.setText(qo6.M0(2131745369, null));
                hmbVar.a.setTranslationY(an.M(24.0f));
                view = hmbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    mh5Var = new cla(context, krdVar);
                    mh5Var.setTag(-33024);
                    if (z) {
                        mh5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    mh5Var = new ala(context, krdVar);
                    mh5Var.setTag(-33024);
                    if (z) {
                        mh5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    mh5Var = new mh5(context, krdVar);
                    mh5Var.setTag(-33024);
                    if (z) {
                        mh5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    hod hodVar = new hod(context, krdVar);
                    hodVar.n = (byte) 16;
                    hodVar.y = 19;
                    view = hodVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = mh5Var;
            }
        }
        return new yn9(view);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof jla) {
            ((jla) view).g(this.H, false);
        }
    }
}
