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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ez5 extends yx0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public rb2 k1;
    public az5 l1;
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
    public cz5 x1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, cz5 cz5Var) {
        int i2;
        ViewGroup viewGroup;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            Dialog l23Var = new l23(eVar, arrayList, j, cz5Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(l23Var);
                return;
            } else {
                l23Var.show();
                return;
            }
        }
        byte b = 0;
        ez5 ez5Var = new ez5(context, false);
        ez5Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ez5Var.o1 = arrayList2;
        ez5Var.x1 = cz5Var;
        ez5Var.r1 = i;
        Drawable e = m00.e(context, R.drawable.sheet_shadow_round);
        ez5Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) ez5Var.o1.get(i3);
                    if (a87.B1(peer2) == selfId) {
                        ez5Var.t1 = peer2;
                        ez5Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long B12 = a87.B1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) ez5Var.o1.get(i4);
                    if (a87.B1(peer3) == B12) {
                        ez5Var.t1 = peer3;
                        ez5Var.s1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                ez5Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = ez5Var.h1;
            i2 = ctb.w0(null, ctb.Wg, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int w0 = ctb.w0(null, ctb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            ez5Var.i1 = true;
            ez5Var.j1 = w0;
            ez5Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = w0;
        }
        ez5Var.H(i2);
        if (ez5Var.r1 == 0) {
            yy5 yy5Var = new yy5(ez5Var, context);
            yy5Var.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(yy5Var);
            ez5Var.N = nestedScrollView;
            viewGroup = yy5Var;
        } else {
            zy5 zy5Var = new zy5(ez5Var, context);
            ez5Var.b = zy5Var;
            zy5Var.setWillNotDraw(false);
            ViewGroup viewGroup2 = ez5Var.b;
            int i5 = ez5Var.s0;
            viewGroup2.setPadding(i5, 0, i5, 0);
            viewGroup = zy5Var;
        }
        TLRPC.Chat M0 = fg7.s1(ez5Var.a).M0(Long.valueOf(-j));
        az5 az5Var = new az5(ez5Var, context);
        ez5Var.l1 = az5Var;
        ez5Var.getContext();
        az5Var.setLayoutManager(new b86(ez5Var.r1 == 0 ? 0 : 1, false));
        az5Var.setAdapter(new dz5(ez5Var, context));
        az5Var.setVerticalScrollBarEnabled(false);
        az5Var.setClipToPadding(false);
        az5Var.setEnabled(true);
        az5Var.setSelectorDrawableColor(0);
        aub.l(az5Var, 21, ctb.A5, null);
        az5Var.setOnScrollListener(new bz5(ez5Var));
        az5Var.setOnItemClickListener(new l0(ez5Var, M0, (byte) 14));
        if (i != 0) {
            viewGroup.addView(az5Var, uxe.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            az5Var.setSelectorDrawableColor(0);
            az5Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            u69 u69Var = new u69(context);
            u69Var.setAutoRepeat(true);
            u69Var.f(R.raw.utyan_schedule, nr7.E1, nr7.E1, null);
            u69Var.d();
            viewGroup.addView(u69Var, uxe.t(nr7.p2, nr7.p2, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        ez5Var.m1 = textView;
        yo8.v(textView, 1, 20.0f);
        if (i == 2) {
            aub.X(textView, ctb.eh, null);
        } else {
            aub.X(textView, ctb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (ae2.W(M0)) {
                textView.setText(ve6.M0(2131744552, null));
            } else {
                textView.setText(ve6.M0(2131744549, null));
            }
            viewGroup.addView(textView, uxe.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(ve6.M0(2131743030, null));
            } else if (ae2.W(M0)) {
                textView.setText(ve6.M0(2131743120, null));
            } else {
                textView.setText(ve6.M0(2131743012, null));
            }
            viewGroup.addView(textView, uxe.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(ez5Var.getContext());
        ez5Var.n1 = textView2;
        if (i == 2) {
            aub.X(textView2, ctb.fh, null);
        } else {
            aub.X(textView2, ctb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = ez5Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long B13 = a87.B1((TLRPC.Peer) ez5Var.o1.get(i6));
            if (B13 < 0) {
                TLRPC.Chat M02 = fg7.s1(ez5Var.a).M0(Long.valueOf(-B13));
                if (!ae2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        ez5Var.n1.setMovementMethod(new cl((byte) 0));
        aub.G(ez5Var.n1, ctb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (!ae2.T(M0) || M0.megagroup) {
                sb.append(ve6.M0(2131742977, null));
            } else {
                sb.append(ve6.M0(2131743102, null));
            }
            if (ez5Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(ve6.M0(2131743087, null));
            } else {
                ez5Var.l1.setVisibility(8);
            }
            ez5Var.n1.setText(sb);
            ez5Var.n1.setGravity(49);
            viewGroup.addView(ez5Var.n1, uxe.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = ez5Var.n1;
            if (z) {
                textView3.setText(ve6.M0(2131742975, null));
            } else {
                textView3.setText(ve6.M0(2131742976, null));
            }
            ez5Var.n1.setGravity((ve6.a0 ? 5 : 3) | 48);
            viewGroup.addView(ez5Var.n1, uxe.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            viewGroup.addView(ez5Var.l1, uxe.t(ez5Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        rb2 rb2Var = new rb2(ez5Var, context, false);
        ez5Var.k1 = rb2Var;
        ((View) rb2Var.d).setOnClickListener(new xy5(ez5Var, cz5Var, b));
        if (ez5Var.r1 == 0) {
            viewGroup.addView(rb2Var, uxe.t(-1, 50, 51, 0, 0, 0, 0));
            rb2 rb2Var2 = new rb2(ez5Var, context, true);
            if (ae2.W(M0)) {
                rb2Var2.a(ve6.M0(2131743106, null), false);
            } else {
                rb2Var2.a(ve6.M0(2131742985, null), false);
            }
            ((View) rb2Var2.d).setOnClickListener(new td5(ez5Var, (byte) 12));
            viewGroup.addView(rb2Var2, uxe.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            viewGroup.addView(rb2Var, uxe.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        ez5Var.B0(M0, false);
        if (eVar == null) {
            ez5Var.show();
        } else if (eVar.getParentActivity() != null) {
            eVar.showDialog(ez5Var);
        }
    }

    public static void y0(Activity activity, long j, k5 k5Var, ni7 ni7Var) {
        int i = B1;
        int i2 = k5Var.a;
        char c = 1;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            ni7Var.i(y1.size() == 1);
            return;
        }
        hd hdVar = new hd(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = fg7.s1(i2).j1(j);
        hdVar.setOnCancelListener(new wy5(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new rt0(hdVar, j, k5Var, ni7Var)), c == true ? 1 : 0));
        try {
            hdVar.q(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, cz5 cz5Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            byte b = 0;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() != 1 || i == 0) {
                    A0(context, j, y1, eVar, i, peer, cz5Var);
                    return;
                } else {
                    cz5Var.a(fg7.s1(i3).j1(a87.B1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                }
            }
            hd hdVar = new hd(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = fg7.s1(i3).j1(j);
            hdVar.setOnCancelListener(new wy5(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new g45(hdVar, k5Var, cz5Var, j, context, eVar, i, peer)), b));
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
                rb2Var.a(ve6.a0("VoipChannelStartVoiceChat", null, 2131743099, new Object[0]), z);
                return;
            } else {
                rb2Var.a(ve6.a0("VoipGroupStartVoiceChat", null, 2131742968, new Object[0]), z);
                return;
            }
        }
        long B12 = a87.B1(this.s1);
        boolean D = bh3.D(B12);
        int i = this.a;
        if (D) {
            rb2Var.a(ve6.a0("VoipGroupContinueAs", null, 2131743035, ogc.k(fg7.s1(i).X1(Long.valueOf(B12)), true)), z);
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-B12));
            rb2Var.a(ve6.a0("VoipGroupContinueAs", null, 2131743035, M0 != null ? M0.title : ""), z);
        }
    }

    public final void C0() {
        az5 az5Var = this.l1;
        if (this.r1 != 0) {
            if (az5Var.getChildCount() <= 0) {
                int paddingTop = az5Var.getPaddingTop();
                this.q1 = paddingTop;
                az5Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = az5Var.getChildAt(0);
            db9 db9Var = (db9) az5Var.H(childAt);
            int top = childAt.getTop() - gl.M(9.0f);
            if (top > 0 && db9Var != null && db9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(gl.M(19.0f) + top);
                this.n1.setTranslationY(gl.M(56.0f) + top);
                this.q1 = i;
                az5Var.setTopGlowOffset(i);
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
            int w0 = ctb.w0(null, ctb.h5, false);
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
            ae4.g(e, true);
        }
    }
}
