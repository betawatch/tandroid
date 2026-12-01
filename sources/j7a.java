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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class j7a extends ka {
    public final atb d;
    public final Context e;
    public ub9 f;
    public ArrayList n;
    public boolean s;
    public m85 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public j7a(atb atbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = atbVar;
        lm9 lm9Var = new lm9(this, (byte) 4);
        vi7 a0 = vi7.a0(dgc.t0);
        a0.a.c(new j30(a0, lm9Var, (byte) 8));
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = fg7.s1(dgc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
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

    @Override // cc9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // cc9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((i7a) arrayList.get(i)).a;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        i7a i7aVar = (i7a) arrayList.get(i);
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            a8a a8aVar = (a8a) view;
            i7aVar.getClass();
            TLRPC.User user = i7aVar.c;
            if (user != null) {
                a8aVar.setUser(user);
                String str = i7aVar.g;
                if (str != null) {
                    a8aVar.setSubtitle(str);
                    cub.W(a8aVar.e, etb.r5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = i7aVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        a8aVar.setUser(dgc.h(dgc.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        a8aVar.setUser(fg7.s1(dgc.t0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = fg7.s1(dgc.t0).M0(Long.valueOf(inputPeer.chat_id));
                        a8aVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = fg7.s1(dgc.t0).M0(Long.valueOf(inputPeer.channel_id));
                        a8aVar.h(F(M02), M02);
                    }
                }
            }
            a8aVar.c(i7aVar.j, false);
            a8aVar.i(false, 1.0f);
            int i5 = i + 1;
            a8aVar.setDivider(i5 >= this.n.size() || ((i7a) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((i7a) this.n.get(i5)).a == 7) {
                a8aVar.setDivider(false);
            }
            a8aVar.setOptions(i7aVar.m);
            ugc ugcVar = i7aVar.n;
            ugc ugcVar2 = i7aVar.o;
            ImageView imageView = a8aVar.G;
            ImageView imageView2 = a8aVar.E;
            boolean z2 = ugcVar != null;
            a8aVar.y = z2;
            imageView2.setVisibility((z2 && a8aVar.H) ? 0 : 8);
            imageView2.setOnClickListener(ugcVar);
            z = ugcVar2 != null;
            a8aVar.F = z;
            if (z && a8aVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(ugcVar2);
            a8aVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            r7a r7aVar = (r7a) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((i7a) this.n.get(i2)).a != 7;
            r7aVar.w = i7aVar.e;
            r7aVar.f();
            r7aVar.setDivider(z);
            r7aVar.c(i7aVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = i7aVar.k;
            if (i6 < 0) {
                i6 = (int) (gl.q.y * 0.3f);
            }
            view.setLayoutParams(new lc9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((t7a) view).setLetter(i7aVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((a8b) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                xpb xpbVar = (xpb) view;
                xpbVar.g(etb.v6, etb.u6);
                xpbVar.o(i7aVar.i, i7aVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == i7aVar.p) {
                        return;
                    }
                    gl.C2(i7aVar.p);
                    frameLayout.addView(i7aVar.p, vxe.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        m85 m85Var = (m85) view;
        if (TextUtils.equals(m85Var.getText(), i7aVar.f)) {
            String str2 = i7aVar.g;
            if (str2 == null) {
                str2 = "";
            }
            m85Var.a(str2, i7aVar.l);
        } else {
            m85Var.setText(yw3.p(i7aVar.f, m85Var.getTextView(), null));
            if (!TextUtils.isEmpty(i7aVar.g)) {
                String str3 = i7aVar.g;
                hnb hnbVar = i7aVar.l;
                ri riVar = m85Var.b;
                riVar.c(str3, false, true);
                riVar.setOnClickListener(hnbVar);
                riVar.setVisibility(0);
            }
        }
        this.w = m85Var;
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View m85Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new a8a(this.e, this.x, this.y, this.d, this.s);
        } else {
            atb atbVar = this.d;
            if (i == 5) {
                a8b a8bVar = new a8b(context, null, 1, atbVar);
                a8bVar.d.setText(ue6.M0(2131747888, null));
                a8bVar.e.setText(ue6.M0(2131745525, null));
                a8bVar.a.setTranslationY(gl.M(24.0f));
                view = a8bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    m85Var = new t7a(context, atbVar);
                    m85Var.setTag(-33024);
                    if (z) {
                        m85Var.setBackground(null);
                    }
                } else if (i == 6) {
                    m85Var = new r7a(context, atbVar);
                    m85Var.setTag(-33024);
                    if (z) {
                        m85Var.setBackground(null);
                    }
                } else if (i == 8) {
                    m85Var = new m85(context, atbVar);
                    m85Var.setTag(-33024);
                    if (z) {
                        m85Var.setBackground(null);
                    }
                } else if (i == 9) {
                    xpb xpbVar = new xpb(context, atbVar);
                    xpbVar.n = (byte) 16;
                    xpbVar.x = 19;
                    view = xpbVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = m85Var;
            }
        }
        return new eb9(view);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof a8a) {
            ((a8a) view).g(this.E, false);
        }
    }
}
