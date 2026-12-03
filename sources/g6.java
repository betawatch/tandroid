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
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        uz6 uz6Var;
        uz6 uz6Var2;
        uz6 uz6Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((f9) this.b).b();
                break;
            case 1:
                ad adVar = (ad) this.b;
                if (view == adVar.i && (message = adVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                adVar.z.obtainMessage(1, adVar.b).sendToTarget();
                break;
            case 2:
                g91 g91Var = (g91) this.b;
                j91 j91Var = g91Var.y;
                if (g91Var.n != null && j91Var.H) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < g91Var.d) {
                        h91 h91Var = (h91) g91Var.n.get(b, null);
                        if (h91Var != null) {
                            if (i2 == -1) {
                                i2 = h91Var.h;
                            }
                            i3 = h91Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        j91Var.Q = i2;
                        j91Var.R = i3;
                        j91Var.C0();
                        j91Var.t0();
                        break;
                    }
                }
                break;
            case 3:
                t31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                eg2 eg2Var = (eg2) this.b;
                bw1 bw1Var = eg2Var.q1;
                w22 w22Var = new w22(bw1Var.getParentActivity(), bw1Var, false, false, false, bw1Var.getResourceProvider());
                eg2Var.N1 = w22Var;
                w22Var.Y0(of6.M0(2131752096, null));
                w22 w22Var2 = eg2Var.N1;
                w22Var2.d3 = new xf2(eg2Var);
                w22Var2.X0(1, false);
                eg2Var.N1.v0();
                eg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                eg2Var.N1.show();
                eg2Var.O1 = new eu(eg2Var, eg2Var.getContext());
                un unVar = new un(eg2Var.getContext(), true, true, true);
                eg2Var.P1 = unVar;
                unVar.setTextSize(ol.M(14.0f));
                eg2Var.P1.setText(of6.M0(2131745252, null));
                eg2Var.P1.setGravity(17);
                un unVar2 = eg2Var.P1;
                int i4 = wtb.Fi;
                uub.U(unVar2, i4, eg2Var.H0);
                eg2Var.O1.addView(eg2Var.P1, sye.e(-1, -2, 17));
                eu euVar = eg2Var.O1;
                int M = ol.M(0.0f);
                int i5 = wtb.d6;
                int v0 = wtb.v0(i5, eg2Var.H0);
                int o = lo2.o(wtb.v0(i4, eg2Var.H0), 76);
                uub.R(euVar, wtb.i0(M, M, M, M, v0, o, o), uub.M(i5), uub.g(i4, 76), eg2Var.H0);
                eg2Var.O1.setOnClickListener(new pf2(eg2Var, b));
                eg2Var.N1.y2.addView(eg2Var.O1, sye.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                r34 r34Var = (r34) this.b;
                r44 r44Var = r34Var.G;
                rfd rfdVar = new rfd(r44Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(r44Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(ol.M(21.0f), 0, ol.M(21.0f), 0);
                ImageView imageView = new ImageView(r44Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, sye.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(r44Var.getContext());
                ig4.u(15.0f, 2131751121, 1, textView, null);
                uub.X(textView, wtb.n5, r44Var.a2);
                textView.setGravity(of6.a0 ? 5 : 3);
                textView.setTypeface(ol.o());
                linearLayout.addView(textView, sye.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(r44Var.getContext());
                textView2.setText(ol.T2(of6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                uub.X(textView2, wtb.j5, r44Var.a2);
                textView2.setGravity(of6.a0 ? 5 : 3);
                linearLayout.addView(textView2, sye.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(r44Var.getContext());
                Object obj = r34Var.x;
                if (obj == null) {
                    obj = r44Var.X0;
                }
                textView3.setText(of6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                uub.X(textView3, wtb.k5, r44Var.a2);
                textView3.setGravity(of6.a0 ? 5 : 3);
                linearLayout.addView(textView3, sye.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new o34(this, zArr, rfdVar));
                ((ky0) rfdVar.a).N = linearLayout;
                rfdVar.W0();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((bp4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                tg5 tg5Var = (tg5) view;
                boolean z = tg5Var.E;
                gx5 gx5Var = (gx5) this.b;
                if (z) {
                    gx5Var.Z1 = null;
                    gx5Var.V1.l(tg5Var.getUid());
                    gx5Var.K1.b(tg5Var);
                    gx5Var.I0(true);
                    ol.W3(gx5Var.j1);
                    break;
                } else {
                    tg5 tg5Var2 = gx5Var.Z1;
                    if (tg5Var2 != null) {
                        tg5Var2.a();
                    }
                    gx5Var.Z1 = tg5Var;
                    tg5Var.b();
                    break;
                }
            case 8:
                ((f96) this.b).e.callOnClick();
                break;
            case 9:
                ((hz6) this.b).dismiss();
                break;
            case 10:
                kz6 kz6Var = (kz6) this.b;
                sz6 sz6Var = kz6Var.y;
                if (sz6Var.N != null) {
                    sz6Var.I.removeMessages(2);
                }
                sz6Var.N = kz6Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) sz6Var.O.get(kz6Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                kz6Var.u(z2);
                kz6Var.x.setProgress(i);
                kz6Var.v.j(i);
                sz6Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                lz6 lz6Var = (lz6) this.b;
                h07 h07Var = lz6Var.B.x.f;
                f07 f07Var = lz6Var.A;
                h07Var.getClass();
                if (f07Var != null) {
                    h07.b();
                    j35 c = h07.c();
                    if (c.e instanceof vz6) {
                        nz3 b2 = c.d.b(f07Var);
                        if (b2 == null || (uz6Var = (uz6) b2.b) == null || !uz6Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((vz6) c.e).o(Collections.singletonList(f07Var.b));
                        }
                        lz6Var.w.setVisibility(4);
                        lz6Var.x.setVisibility(0);
                        break;
                    } else {
                        jnb.g("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    g7d.j("route must not be null");
                    break;
                }
                break;
            case 12:
                pz6 pz6Var = (pz6) this.b;
                boolean v = pz6Var.v(pz6Var.v);
                boolean z3 = !v;
                boolean e = pz6Var.v.e();
                qz6 qz6Var = pz6Var.I;
                if (!v) {
                    h07 h07Var2 = qz6Var.x.f;
                    f07 f07Var2 = pz6Var.v;
                    h07Var2.getClass();
                    if (f07Var2 == null) {
                        g7d.j("route must not be null");
                        break;
                    } else {
                        h07.b();
                        j35 c2 = h07.c();
                        if (!(c2.e instanceof vz6)) {
                            jnb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            nz3 b3 = c2.d.b(f07Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(f07Var2) || b3 == null || (uz6Var3 = (uz6) b3.b) == null || !uz6Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + f07Var2);
                            } else {
                                ((vz6) c2.e).m(f07Var2.b);
                            }
                        }
                    }
                } else {
                    h07 h07Var3 = qz6Var.x.f;
                    f07 f07Var3 = pz6Var.v;
                    h07Var3.getClass();
                    if (f07Var3 == null) {
                        g7d.j("route must not be null");
                        break;
                    } else {
                        h07.b();
                        j35 c3 = h07.c();
                        if (!(c3.e instanceof vz6)) {
                            jnb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            nz3 b4 = c3.d.b(f07Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(f07Var3) || b4 == null || ((uz6Var2 = (uz6) b4.b) != null && !uz6Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + f07Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((vz6) c3.e).n(f07Var3.b);
                            }
                        }
                    }
                }
                pz6Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(qz6Var.x.r.v);
                    for (f07 f07Var4 : DesugarCollections.unmodifiableList(pz6Var.v.v)) {
                        if (unmodifiableList.contains(f07Var4) != z3) {
                            kz6 kz6Var2 = (kz6) qz6Var.x.M.get(f07Var4.c);
                            if (kz6Var2 instanceof pz6) {
                                ((pz6) kz6Var2).w(z3, true);
                            }
                        }
                    }
                }
                sz6 sz6Var2 = qz6Var.x;
                f07 f07Var5 = pz6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(sz6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (f07Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(f07Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((f07) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = sz6Var2.j0 && DesugarCollections.unmodifiableList(sz6Var2.r.v).size() > 1;
                boolean z5 = sz6Var2.j0 && max >= 2;
                if (z4 != z5) {
                    od9 L = sz6Var2.J.L(0);
                    if (L instanceof mz6) {
                        mz6 mz6Var = (mz6) L;
                        qz6Var.D(z5 ? mz6Var.A : 0, mz6Var.a);
                        break;
                    }
                }
                break;
            case 13:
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
            case 14:
                if (((kga) this.b).a.getImageReceiver().y() != null && !((kga) this.b).a.getImageReceiver().y().l0) {
                    ((kga) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((kga) this.b).a.getImageReceiver().y().D(false);
                    break;
                }
                break;
            case 15:
                k11.u((Activity) this.b, of6.M0(2131744898, null));
                break;
            case 16:
                d3c d3cVar = ((Toolbar) this.b).f0;
                g67 g67Var = d3cVar != null ? d3cVar.b : null;
                if (g67Var != null) {
                    g67Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((q5c) this.b).L0(true);
                break;
        }
    }
}
