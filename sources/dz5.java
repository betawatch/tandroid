// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dz5 extends yx0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public rb2 k1;
    public zy5 l1;
    public TextView m1;
    public TextView n1;
    public ArrayList o1;
    public boolean p1;
    public int q1;
    public int r1;
    public TLRPC.Peer s1;
    public TLRPC.Peer t1;
    public TLRPC.InputPeer u1;
    public boolean v1;
    public boolean w1;
    public bz5 x1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, bz5 bz5Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog l23Var = new l23(eVar, arrayList, j, bz5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(l23Var);
                return;
            } else {
                l23Var.show();
                return;
            }
        }
        byte b = 0;
        dz5 dz5Var = new dz5(context, false);
        dz5Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        dz5Var.o1 = arrayList2;
        dz5Var.x1 = bz5Var;
        dz5Var.r1 = i;
        Drawable e = m00.e(context, R.drawable.sheet_shadow_round);
        dz5Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) dz5Var.o1.get(i3);
                    if (z77.B1(peer2) == selfId) {
                        dz5Var.t1 = peer2;
                        dz5Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long B12 = z77.B1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) dz5Var.o1.get(i4);
                    if (z77.B1(peer3) == B12) {
                        dz5Var.t1 = peer3;
                        dz5Var.s1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                dz5Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = dz5Var.h1;
            i2 = etb.w0(null, etb.Wg, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int w0 = etb.w0(null, etb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            dz5Var.i1 = true;
            dz5Var.j1 = w0;
            dz5Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = w0;
        }
        dz5Var.H(i2);
        if (dz5Var.r1 == 0) {
            xy5 xy5Var = new xy5(dz5Var, context);
            xy5Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(xy5Var);
            dz5Var.N = nestedScrollView;
            viewGroup = xy5Var;
        } else {
            yy5 yy5Var = new yy5(dz5Var, context);
            dz5Var.b = yy5Var;
            yy5Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = dz5Var.b;
            int i5 = dz5Var.s0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = yy5Var;
        }
        TLRPC.Chat M0 = fg7.s1(dz5Var.a).M0(Long.valueOf(-j));
        zy5 zy5Var = new zy5(dz5Var, context);
        dz5Var.l1 = zy5Var;
        dz5Var.getContext();
        zy5Var.setLayoutManager(new a86(dz5Var.r1 == 0 ? 0 : 1, false));
        zy5Var.setAdapter(new cz5(dz5Var, context));
        zy5Var.setVerticalScrollBarEnabled(false);
        zy5Var.setClipToPadding(false);
        zy5Var.setEnabled(true);
        zy5Var.setSelectorDrawableColor(0);
        cub.l(zy5Var, 21, etb.A5, null);
        zy5Var.setOnScrollListener(new az5(dz5Var));
        zy5Var.setOnItemClickListener(new l0(dz5Var, M0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(zy5Var, vxe.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            zy5Var.setSelectorDrawableColor(0);
            zy5Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            w69 w69Var = new w69(context);
            w69Var.setAutoRepeat(true);
            w69Var.f(R.raw.utyan_schedule, or7.E1, or7.E1, null);
            w69Var.d();
            viewGroup.addView(w69Var, vxe.t(or7.p2, or7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        dz5Var.m1 = textView;
        zo8.v(textView, 1, 20.0f);
        if (i == 2) {
            cub.X(textView, etb.eh, null);
        } else {
            cub.X(textView, etb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (ae2.W(M0)) {
                textView.setText(ue6.M0(2131744547, null));
            } else {
                textView.setText(ue6.M0(2131744544, null));
            }
            viewGroup.addView(textView, vxe.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(ue6.M0(2131743025, null));
            } else if (ae2.W(M0)) {
                textView.setText(ue6.M0(2131743115, null));
            } else {
                textView.setText(ue6.M0(2131743007, null));
            }
            viewGroup.addView(textView, vxe.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(dz5Var.getContext());
        dz5Var.n1 = textView2;
        if (i == 2) {
            cub.X(textView2, etb.fh, null);
        } else {
            cub.X(textView2, etb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = dz5Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long B13 = z77.B1((TLRPC.Peer) dz5Var.o1.get(i6));
            if (B13 < 0) {
                TLRPC.Chat M02 = fg7.s1(dz5Var.a).M0(Long.valueOf(-B13));
                if (!ae2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        dz5Var.n1.setMovementMethod(new cl((byte) 0));
        cub.G(dz5Var.n1, etb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!ae2.T(M0) || M0.megagroup) {
                sb.append(ue6.M0(2131742972, null));
            } else {
                sb.append(ue6.M0(2131743097, null));
            }
            if (dz5Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(ue6.M0(2131743082, null));
            } else {
                dz5Var.l1.setVisibility(8);
            }
            dz5Var.n1.setText(sb);
            dz5Var.n1.setGravity(49);
            viewGroup.addView(dz5Var.n1, vxe.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = dz5Var.n1;
            if (z) {
                textView3.setText(ue6.M0(2131742970, null));
            } else {
                textView3.setText(ue6.M0(2131742971, null));
            }
            dz5Var.n1.setGravity((ue6.a0 ? 5 : 3) | 48);
            viewGroup.addView(dz5Var.n1, vxe.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(dz5Var.l1, vxe.t(dz5Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        rb2 rb2Var = new rb2(dz5Var, context, false);
        dz5Var.k1 = rb2Var;
        ((View) rb2Var.d).setOnClickListener(new wy5(dz5Var, bz5Var, b));
        if (dz5Var.r1 == 0) {
            viewGroup.addView(rb2Var, vxe.t(-1, 50, 51, 0, 0, 0, 0));
            rb2 rb2Var2 = new rb2(dz5Var, context, true);
            if (ae2.W(M0)) {
                rb2Var2.a(ue6.M0(2131743101, null), false);
            } else {
                rb2Var2.a(ue6.M0(2131742980, null), false);
            }
            ((View) rb2Var2.d).setOnClickListener(new sd5(dz5Var, (byte) 12));
            viewGroup.addView(rb2Var2, vxe.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(rb2Var, vxe.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        dz5Var.B0(M0, false);
        if (eVar == null) {
            dz5Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(dz5Var);
        }
    }

    public static void y0(Activity activity, long j, k5 k5Var, mi7 mi7Var) {
        int i = B1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            mi7Var.i(y1.size() == 1);
            return;
        }
        hd hdVar = new hd(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = fg7.s1(i2).j1(j);
        hdVar.setOnCancelListener(new vy5(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new rt0(hdVar, j, k5Var, mi7Var)), c == true ? 1 : 0));
        try {
            hdVar.q(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, bz5 bz5Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() != 1 || i == 0) {
                    A0(context, j, y1, eVar, i, peer, bz5Var);
                    return;
                } else {
                    bz5Var.a(fg7.s1(i3).j1(z77.B1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                }
            }
            hd hdVar = new hd(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = fg7.s1(i3).j1(j);
            hdVar.setOnCancelListener(new vy5(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new f45(hdVar, k5Var, bz5Var, j, context, eVar, i, peer)), b));
            try {
                hdVar.q(500L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    public final void B0(TLRPC.Chat chat, boolean z) {
        rb2 rb2Var = this.k1;
        if (this.r1 == 0) {
            if (ae2.W(chat)) {
                rb2Var.a(ue6.a0("VoipChannelStartVoiceChat", null, 2131743094, new Object[0]), z);
                return;
            } else {
                rb2Var.a(ue6.a0("VoipGroupStartVoiceChat", null, 2131742963, new Object[0]), z);
                return;
            }
        }
        long B12 = z77.B1(this.s1);
        boolean D = bh3.D(B12);
        int i = this.a;
        if (D) {
            rb2Var.a(ue6.a0("VoipGroupContinueAs", null, 2131743030, rgc.k(fg7.s1(i).X1(Long.valueOf(B12)), true)), z);
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-B12));
            rb2Var.a(ue6.a0("VoipGroupContinueAs", null, 2131743030, M0 != null ? M0.title : ""), z);
        }
    }

    public final void C0() {
        zy5 zy5Var = this.l1;
        if (this.r1 != 0) {
            if (zy5Var.getChildCount() <= 0) {
                int paddingTop = zy5Var.getPaddingTop();
                this.q1 = paddingTop;
                zy5Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = zy5Var.getChildAt(0);
            eb9 eb9Var = (eb9) zy5Var.H(childAt);
            int top = childAt.getTop() - gl.M(9.0f);
            if (top > 0 && eb9Var != null && eb9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(gl.M(19.0f) + top);
                this.n1.setTranslationY(gl.M(56.0f) + top);
                this.q1 = i;
                zy5Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override // yx0
    public final void F() {
        super.F();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            this.x1.a(inputPeer, this.o1.size() > 1, this.v1, false);
        }
    }

    @Override // yx0
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int w0 = etb.w0(null, etb.h5, false);
            if (!this.i1 || (drawable = this.h1) == null || w0 == this.j1) {
                return;
            }
            this.j1 = w0;
            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
