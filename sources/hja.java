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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hja extends oa {
    public final f6c d;
    public final Context e;
    public bn9 f;
    public ArrayList n;
    public boolean s;
    public og5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public hja(f6c f6cVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = f6cVar;
        nx9 nx9Var = new nx9(this, (byte) 4);
        sr7 a0 = sr7.a0(ztc.w0);
        a0.a.b(new n40(a0, nx9Var, (byte) 10));
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ep7.s1(ztc.w0).N0(chat.id);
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

    @Override // gn9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // gn9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((gja) arrayList.get(i)).a;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        gja gjaVar = (gja) arrayList.get(i);
        int i3 = co9Var.f;
        View view = co9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            yja yjaVar = (yja) view;
            gjaVar.getClass();
            TLRPC.User user = gjaVar.c;
            if (user != null) {
                yjaVar.setUser(user);
                String str = gjaVar.g;
                if (str != null) {
                    yjaVar.setSubtitle(str);
                    m7c.W(yjaVar.e, j6c.l5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = gjaVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        yjaVar.setUser(ztc.h(ztc.w0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        yjaVar.setUser(ep7.s1(ztc.w0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(inputPeer.chat_id));
                        yjaVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = ep7.s1(ztc.w0).M0(Long.valueOf(inputPeer.channel_id));
                        yjaVar.h(F(M02), M02);
                    }
                }
            }
            yjaVar.c(gjaVar.j, false);
            yjaVar.i(false, 1.0f);
            int i5 = i + 1;
            yjaVar.setDivider(i5 >= this.n.size() || ((gja) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((gja) this.n.get(i5)).a == 7) {
                yjaVar.setDivider(false);
            }
            yjaVar.setOptions(gjaVar.m);
            puc pucVar = gjaVar.n;
            puc pucVar2 = gjaVar.o;
            ImageView imageView = yjaVar.J;
            ImageView imageView2 = yjaVar.H;
            boolean z2 = pucVar != null;
            yjaVar.y = z2;
            imageView2.setVisibility((z2 && yjaVar.K) ? 0 : 8);
            imageView2.setOnClickListener(pucVar);
            z = pucVar2 != null;
            yjaVar.I = z;
            if (z && yjaVar.K) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(pucVar2);
            yjaVar.g(this.H, false);
            return;
        }
        if (i3 == 6) {
            pja pjaVar = (pja) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((gja) this.n.get(i2)).a != 7;
            pjaVar.w = gjaVar.e;
            pjaVar.f();
            pjaVar.setDivider(z);
            pjaVar.c(gjaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = gjaVar.k;
            if (i6 < 0) {
                i6 = (int) (cm.q.y * 0.3f);
            }
            view.setLayoutParams(new on9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((rja) view).setLetter(gjaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((rkb) view).b.getImageReceiver().v0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                b3c b3cVar = (b3c) view;
                b3cVar.g(j6c.p6, j6c.o6);
                b3cVar.o(gjaVar.i, gjaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == gjaVar.p) {
                        return;
                    }
                    cm.E2(gjaVar.p);
                    frameLayout.addView(gjaVar.p, zdf.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        og5 og5Var = (og5) view;
        if (TextUtils.equals(og5Var.getText(), gjaVar.f)) {
            String str2 = gjaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            og5Var.a(str2, gjaVar.l);
        } else {
            og5Var.setText(m14.q(gjaVar.f, og5Var.getTextView(), null));
            if (!TextUtils.isEmpty(gjaVar.g)) {
                String str3 = gjaVar.g;
                n0c n0cVar = gjaVar.l;
                nj njVar = og5Var.b;
                njVar.c(str3, false, true);
                njVar.setOnClickListener(n0cVar);
                njVar.setVisibility(0);
            }
        }
        this.w = og5Var;
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View og5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new yja(this.e, this.x, this.y, this.d, this.s);
        } else {
            f6c f6cVar = this.d;
            if (i == 5) {
                rkb rkbVar = new rkb(context, null, 1, f6cVar);
                rkbVar.d.setText(on6.M0(2131747777, null));
                rkbVar.e.setText(on6.M0(2131745411, null));
                rkbVar.a.setTranslationY(cm.M(24.0f));
                view = rkbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    og5Var = new rja(context, f6cVar);
                    og5Var.setTag(-33024);
                    if (z) {
                        og5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    og5Var = new pja(context, f6cVar);
                    og5Var.setTag(-33024);
                    if (z) {
                        og5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    og5Var = new og5(context, f6cVar);
                    og5Var.setTag(-33024);
                    if (z) {
                        og5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    b3c b3cVar = new b3c(context, f6cVar);
                    b3cVar.n = (byte) 16;
                    b3cVar.y = 19;
                    view = b3cVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = og5Var;
            }
        }
        return new lm9(view);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof yja) {
            ((yja) view).g(this.H, false);
        }
    }
}
