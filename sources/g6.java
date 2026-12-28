// default package

import android.app.Activity;
import android.graphics.drawable.AnimationDrawable;
import android.os.Message;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.mediarouter.app.MediaRouteExpandCollapseButton;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener;
        d27 d27Var;
        d27 d27Var2;
        d27 d27Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((g9) this.b).b();
                break;
            case 1:
                be beVar = (be) this.b;
                if (view == beVar.i && (message = beVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                beVar.z.obtainMessage(1, beVar.b).sendToTarget();
                break;
            case 2:
                aa1 aa1Var = (aa1) this.b;
                da1 da1Var = aa1Var.y;
                if (aa1Var.n != null && da1Var.K) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < aa1Var.d) {
                        ba1 ba1Var = (ba1) aa1Var.n.get(b, null);
                        if (ba1Var != null) {
                            if (i2 == -1) {
                                i2 = ba1Var.h;
                            }
                            i3 = ba1Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        da1Var.T = i2;
                        da1Var.U = i3;
                        da1Var.K0();
                        da1Var.B0();
                        break;
                    }
                }
                break;
            case 3:
                n41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                hg2 hg2Var = (hg2) this.b;
                yv1 yv1Var = hg2Var.t1;
                v22 v22Var = new v22(yv1Var.getParentActivity(), yv1Var, false, false, false, yv1Var.getResourceProvider());
                hg2Var.Q1 = v22Var;
                v22Var.Y0(ki6.M0(2131752062, null));
                v22 v22Var2 = hg2Var.Q1;
                v22Var2.g3 = new i75((Object) hg2Var, (byte) 23);
                v22Var2.X0(1, false);
                hg2Var.Q1.v0();
                hg2Var.Q1.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                hg2Var.Q1.show();
                hg2Var.R1 = new u6a(hg2Var, hg2Var.getContext());
                vo voVar = new vo(hg2Var.getContext(), true, true, true);
                hg2Var.S1 = voVar;
                voVar.setTextSize(nm.M(14.0f));
                hg2Var.S1.setText(ki6.M0(2131745093, null));
                hg2Var.S1.setGravity(17);
                vo voVar2 = hg2Var.S1;
                int i4 = aje.xi;
                cke.U(voVar2, i4, hg2Var.K0);
                hg2Var.R1.addView(hg2Var.S1, nqh.e(-1, -2, 17));
                u6a u6aVar = hg2Var.R1;
                int M = nm.M(0.0f);
                int i5 = aje.X5;
                int u0 = aje.u0(i5, hg2Var.K0);
                int p = ro2.p(aje.u0(i4, hg2Var.K0), 76);
                cke.R(u6aVar, aje.h0(M, M, M, M, u0, p, p), cke.M(i5), cke.g(i4, 76), hg2Var.K0);
                hg2Var.R1.setOnClickListener(new uf2(hg2Var, b));
                hg2Var.Q1.B2.addView(hg2Var.R1, nqh.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                u44 u44Var = (u44) this.b;
                t54 t54Var = u44Var.J;
                i75 i75Var = new i75(t54Var.getContext(), (wie) null);
                LinearLayout linearLayout = new LinearLayout(t54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
                ImageView imageView = new ImageView(t54Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, nqh.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(t54Var.getContext());
                rh4.u(15.0f, 2131751087, 1, textView, null);
                cke.X(textView, aje.h5, t54Var.d2);
                textView.setGravity(ki6.a0 ? 5 : 3);
                textView.setTypeface(nm.o());
                linearLayout.addView(textView, nqh.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(t54Var.getContext());
                textView2.setText(nm.X2(ki6.M0(2131751086, null)));
                textView2.setTextSize(1, 15.0f);
                cke.X(textView2, aje.d5, t54Var.d2);
                textView2.setGravity(ki6.a0 ? 5 : 3);
                linearLayout.addView(textView2, nqh.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(t54Var.getContext());
                Object obj = u44Var.x;
                if (obj == null) {
                    obj = t54Var.a1;
                }
                textView3.setText(ki6.a0("EmojiSuggestionsUrl", null, 2131751085, obj));
                textView3.setTextSize(1, 15.0f);
                cke.X(textView3, aje.e5, t54Var.d2);
                textView3.setGravity(ki6.a0 ? 5 : 3);
                linearLayout.addView(textView3, nqh.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new r44(this, zArr, i75Var));
                ((dz0) i75Var.b).Q = linearLayout;
                i75Var.P();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((br4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                pj5 pj5Var = (pj5) view;
                boolean z = pj5Var.H;
                k06 k06Var = (k06) this.b;
                if (z) {
                    k06Var.c2 = null;
                    k06Var.Y1.l(pj5Var.getUid());
                    k06Var.N1.b(pj5Var);
                    k06Var.J0(true);
                    nm.a4(k06Var.m1);
                    break;
                } else {
                    pj5 pj5Var2 = k06Var.c2;
                    if (pj5Var2 != null) {
                        pj5Var2.a();
                    }
                    k06Var.c2 = pj5Var;
                    pj5Var.b();
                    break;
                }
            case 8:
                lb lbVar = (lb) view.getParent();
                ArrayList arrayList = new ArrayList();
                arrayList.add(lbVar.getCurrentChannel());
                gb6 gb6Var = (gb6) ((vc) this.b).d;
                int i6 = gb6.Q2;
                gb6Var.k1(arrayList);
                break;
            case 9:
                ((fc6) this.b).e.callOnClick();
                break;
            case 10:
                ((q17) this.b).dismiss();
                break;
            case 11:
                t17 t17Var = (t17) this.b;
                b27 b27Var = t17Var.y;
                if (b27Var.Q != null) {
                    b27Var.L.removeMessages(2);
                }
                b27Var.Q = t17Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) b27Var.R.get(t17Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                t17Var.u(z2);
                t17Var.x.setProgress(i);
                t17Var.v.j(i);
                b27Var.L.sendEmptyMessageDelayed(2, 500L);
                break;
            case 12:
                u17 u17Var = (u17) this.b;
                q27 q27Var = u17Var.B.x.f;
                o27 o27Var = u17Var.A;
                q27Var.getClass();
                if (o27Var != null) {
                    q27.b();
                    m75 c = q27.c();
                    if (c.e instanceof e27) {
                        mk4 b2 = c.d.b(o27Var);
                        if (b2 == null || (d27Var = (d27) b2.a) == null || !d27Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((e27) c.e).o(Collections.singletonList(o27Var.b));
                        }
                        u17Var.w.setVisibility(4);
                        u17Var.x.setVisibility(0);
                        break;
                    } else {
                        vce.b("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    i1g.h("route must not be null");
                    break;
                }
                break;
            case 13:
                y17 y17Var = (y17) this.b;
                boolean v = y17Var.v(y17Var.v);
                boolean z3 = !v;
                boolean e = y17Var.v.e();
                z17 z17Var = y17Var.I;
                if (!v) {
                    q27 q27Var2 = z17Var.x.f;
                    o27 o27Var2 = y17Var.v;
                    q27Var2.getClass();
                    if (o27Var2 == null) {
                        i1g.h("route must not be null");
                        break;
                    } else {
                        q27.b();
                        m75 c2 = q27.c();
                        if (!(c2.e instanceof e27)) {
                            vce.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            mk4 b3 = c2.d.b(o27Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(o27Var2) || b3 == null || (d27Var3 = (d27) b3.a) == null || !d27Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + o27Var2);
                            } else {
                                ((e27) c2.e).m(o27Var2.b);
                            }
                        }
                    }
                } else {
                    q27 q27Var3 = z17Var.x.f;
                    o27 o27Var3 = y17Var.v;
                    q27Var3.getClass();
                    if (o27Var3 == null) {
                        i1g.h("route must not be null");
                        break;
                    } else {
                        q27.b();
                        m75 c3 = q27.c();
                        if (!(c3.e instanceof e27)) {
                            vce.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            mk4 b4 = c3.d.b(o27Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(o27Var3) || b4 == null || ((d27Var2 = (d27) b4.a) != null && !d27Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + o27Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((e27) c3.e).n(o27Var3.b);
                            }
                        }
                    }
                }
                y17Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(z17Var.x.r.v);
                    for (o27 o27Var4 : DesugarCollections.unmodifiableList(y17Var.v.v)) {
                        if (unmodifiableList.contains(o27Var4) != z3) {
                            t17 t17Var2 = (t17) z17Var.x.P.get(o27Var4.c);
                            if (t17Var2 instanceof y17) {
                                ((y17) t17Var2).w(z3, true);
                            }
                        }
                    }
                }
                b27 b27Var2 = z17Var.x;
                o27 o27Var5 = y17Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(b27Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (o27Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(o27Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((o27) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = b27Var2.m0 && DesugarCollections.unmodifiableList(b27Var2.r.v).size() > 1;
                boolean z5 = b27Var2.m0 && max >= 2;
                if (z4 != z5) {
                    kg9 N = b27Var2.M.N(0);
                    if (N instanceof v17) {
                        v17 v17Var = (v17) N;
                        z17Var.D(z5 ? v17Var.A : 0, v17Var.a);
                        break;
                    }
                }
                break;
            case 14:
                MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) this.b;
                AnimationDrawable animationDrawable = mediaRouteExpandCollapseButton.e;
                AnimationDrawable animationDrawable2 = mediaRouteExpandCollapseButton.d;
                boolean z6 = mediaRouteExpandCollapseButton.n;
                mediaRouteExpandCollapseButton.n = !z6;
                if (z6) {
                    mediaRouteExpandCollapseButton.setImageDrawable(animationDrawable);
                    animationDrawable.start();
                    mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.f);
                } else {
                    mediaRouteExpandCollapseButton.setImageDrawable(animationDrawable2);
                    animationDrawable2.start();
                    mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.h);
                }
                View.OnClickListener onClickListener = mediaRouteExpandCollapseButton.r;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 15:
                sa9 sa9Var = ((lha) this.b).m1;
                if (!sa9Var.b() && sa9Var.getAnimatedDrawable() != null) {
                    sa9Var.getAnimatedDrawable().I(40);
                    sa9Var.d();
                    break;
                }
                break;
            case 16:
                if (((eja) this.b).a.getImageReceiver().x() != null && !((eja) this.b).a.getImageReceiver().x().m0) {
                    ((eja) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((eja) this.b).a.getImageReceiver().x().D(false);
                    break;
                }
                break;
            case 17:
                e21.u((Activity) this.b, ki6.M0(2131744708, null));
                break;
            case 18:
                hse hseVar = ((Toolbar) this.b).i0;
                n87 n87Var = hseVar != null ? hseVar.b : null;
                if (n87Var != null) {
                    n87Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((uue) this.b).T0(true);
                break;
        }
    }
}
