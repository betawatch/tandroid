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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i7a extends ka {
    public final ysb d;
    public final Context e;
    public tb9 f;
    public ArrayList n;
    public boolean s;
    public n85 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public i7a(ysb ysbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = ysbVar;
        km9 km9Var = new km9(this, (byte) 4);
        vi7 a0 = vi7.a0(bgc.t0);
        a0.a.c(new j30(a0, km9Var, (byte) 8));
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = fg7.s1(bgc.t0).N0(chat.id);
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

    @Override // bc9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // bc9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((h7a) arrayList.get(i)).a;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        h7a h7aVar = (h7a) arrayList.get(i);
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            z7a z7aVar = (z7a) view;
            h7aVar.getClass();
            TLRPC.User user = h7aVar.c;
            if (user != null) {
                z7aVar.setUser(user);
                String str = h7aVar.g;
                if (str != null) {
                    z7aVar.setSubtitle(str);
                    aub.W(z7aVar.e, ctb.r5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = h7aVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        z7aVar.setUser(bgc.h(bgc.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        z7aVar.setUser(fg7.s1(bgc.t0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = fg7.s1(bgc.t0).M0(Long.valueOf(inputPeer.chat_id));
                        z7aVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = fg7.s1(bgc.t0).M0(Long.valueOf(inputPeer.channel_id));
                        z7aVar.h(F(M02), M02);
                    }
                }
            }
            z7aVar.c(h7aVar.j, false);
            z7aVar.i(false, 1.0f);
            int i5 = i + 1;
            z7aVar.setDivider(i5 >= this.n.size() || ((h7a) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((h7a) this.n.get(i5)).a == 7) {
                z7aVar.setDivider(false);
            }
            z7aVar.setOptions(h7aVar.m);
            rgc rgcVar = h7aVar.n;
            rgc rgcVar2 = h7aVar.o;
            ImageView imageView = z7aVar.G;
            ImageView imageView2 = z7aVar.E;
            boolean z2 = rgcVar != null;
            z7aVar.y = z2;
            imageView2.setVisibility((z2 && z7aVar.H) ? 0 : 8);
            imageView2.setOnClickListener(rgcVar);
            z = rgcVar2 != null;
            z7aVar.F = z;
            if (z && z7aVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(rgcVar2);
            z7aVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            q7a q7aVar = (q7a) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((h7a) this.n.get(i2)).a != 7;
            q7aVar.w = h7aVar.e;
            q7aVar.f();
            q7aVar.setDivider(z);
            q7aVar.c(h7aVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = h7aVar.k;
            if (i6 < 0) {
                i6 = (int) (gl.q.y * 0.3f);
            }
            view.setLayoutParams(new kc9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((s7a) view).setLetter(h7aVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((z7b) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                vpb vpbVar = (vpb) view;
                vpbVar.g(ctb.v6, ctb.u6);
                vpbVar.o(h7aVar.i, h7aVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == h7aVar.p) {
                        return;
                    }
                    gl.C2(h7aVar.p);
                    frameLayout.addView(h7aVar.p, uxe.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        n85 n85Var = (n85) view;
        if (TextUtils.equals(n85Var.getText(), h7aVar.f)) {
            String str2 = h7aVar.g;
            if (str2 == null) {
                str2 = "";
            }
            n85Var.a(str2, h7aVar.l);
        } else {
            n85Var.setText(zw3.p(h7aVar.f, n85Var.getTextView(), null));
            if (!TextUtils.isEmpty(h7aVar.g)) {
                String str3 = h7aVar.g;
                gnb gnbVar = h7aVar.l;
                ri riVar = n85Var.b;
                riVar.c(str3, false, true);
                riVar.setOnClickListener(gnbVar);
                riVar.setVisibility(0);
            }
        }
        this.w = n85Var;
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View n85Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new z7a(this.e, this.x, this.y, this.d, this.s);
        } else {
            ysb ysbVar = this.d;
            if (i == 5) {
                z7b z7bVar = new z7b(context, null, 1, ysbVar);
                z7bVar.d.setText(ve6.M0(2131747890, null));
                z7bVar.e.setText(ve6.M0(2131745527, null));
                z7bVar.a.setTranslationY(gl.M(24.0f));
                view = z7bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    n85Var = new s7a(context, ysbVar);
                    n85Var.setTag(-33024);
                    if (z) {
                        n85Var.setBackground(null);
                    }
                } else if (i == 6) {
                    n85Var = new q7a(context, ysbVar);
                    n85Var.setTag(-33024);
                    if (z) {
                        n85Var.setBackground(null);
                    }
                } else if (i == 8) {
                    n85Var = new n85(context, ysbVar);
                    n85Var.setTag(-33024);
                    if (z) {
                        n85Var.setBackground(null);
                    }
                } else if (i == 9) {
                    vpb vpbVar = new vpb(context, ysbVar);
                    vpbVar.n = (byte) 16;
                    vpbVar.x = 19;
                    view = vpbVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = n85Var;
            }
        }
        return new db9(view);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof z7a) {
            ((z7a) view).g(this.E, false);
        }
    }
}
