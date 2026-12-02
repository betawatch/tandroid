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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        vz6 vz6Var;
        vz6 vz6Var2;
        vz6 vz6Var3;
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
                w22Var.Y0(pf6.M0(2131752096, null));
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
                eg2Var.P1.setText(pf6.M0(2131745252, null));
                eg2Var.P1.setGravity(17);
                un unVar2 = eg2Var.P1;
                int i4 = xtb.Fi;
                vub.U(unVar2, i4, eg2Var.H0);
                eg2Var.O1.addView(eg2Var.P1, tye.e(-1, -2, 17));
                eu euVar = eg2Var.O1;
                int M = ol.M(0.0f);
                int i5 = xtb.d6;
                int v0 = xtb.v0(i5, eg2Var.H0);
                int o = lo2.o(xtb.v0(i4, eg2Var.H0), 76);
                vub.R(euVar, xtb.i0(M, M, M, M, v0, o, o), vub.M(i5), vub.g(i4, 76), eg2Var.H0);
                eg2Var.O1.setOnClickListener(new pf2(eg2Var, b));
                eg2Var.N1.y2.addView(eg2Var.O1, tye.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                r34 r34Var = (r34) this.b;
                r44 r44Var = r34Var.G;
                sfd sfdVar = new sfd(r44Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(r44Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(ol.M(21.0f), 0, ol.M(21.0f), 0);
                ImageView imageView = new ImageView(r44Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, tye.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(r44Var.getContext());
                jg4.u(15.0f, 2131751121, 1, textView, null);
                vub.X(textView, xtb.n5, r44Var.a2);
                textView.setGravity(pf6.a0 ? 5 : 3);
                textView.setTypeface(ol.o());
                linearLayout.addView(textView, tye.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(r44Var.getContext());
                textView2.setText(ol.T2(pf6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                vub.X(textView2, xtb.j5, r44Var.a2);
                textView2.setGravity(pf6.a0 ? 5 : 3);
                linearLayout.addView(textView2, tye.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(r44Var.getContext());
                Object obj = r34Var.x;
                if (obj == null) {
                    obj = r44Var.X0;
                }
                textView3.setText(pf6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                vub.X(textView3, xtb.k5, r44Var.a2);
                textView3.setGravity(pf6.a0 ? 5 : 3);
                linearLayout.addView(textView3, tye.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new o34(this, zArr, sfdVar));
                ((ky0) sfdVar.a).N = linearLayout;
                sfdVar.W0();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((cp4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                ug5 ug5Var = (ug5) view;
                boolean z = ug5Var.E;
                hx5 hx5Var = (hx5) this.b;
                if (z) {
                    hx5Var.Z1 = null;
                    hx5Var.V1.l(ug5Var.getUid());
                    hx5Var.K1.b(ug5Var);
                    hx5Var.I0(true);
                    ol.W3(hx5Var.j1);
                    break;
                } else {
                    ug5 ug5Var2 = hx5Var.Z1;
                    if (ug5Var2 != null) {
                        ug5Var2.a();
                    }
                    hx5Var.Z1 = ug5Var;
                    ug5Var.b();
                    break;
                }
            case 8:
                ((g96) this.b).e.callOnClick();
                break;
            case 9:
                ((iz6) this.b).dismiss();
                break;
            case 10:
                lz6 lz6Var = (lz6) this.b;
                tz6 tz6Var = lz6Var.y;
                if (tz6Var.N != null) {
                    tz6Var.I.removeMessages(2);
                }
                tz6Var.N = lz6Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) tz6Var.O.get(lz6Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                lz6Var.u(z2);
                lz6Var.x.setProgress(i);
                lz6Var.v.j(i);
                tz6Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                mz6 mz6Var = (mz6) this.b;
                i07 i07Var = mz6Var.B.x.f;
                g07 g07Var = mz6Var.A;
                i07Var.getClass();
                if (g07Var != null) {
                    i07.b();
                    k35 c = i07.c();
                    if (c.e instanceof wz6) {
                        nz3 b2 = c.d.b(g07Var);
                        if (b2 == null || (vz6Var = (vz6) b2.b) == null || !vz6Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((wz6) c.e).o(Collections.singletonList(g07Var.b));
                        }
                        mz6Var.w.setVisibility(4);
                        mz6Var.x.setVisibility(0);
                        break;
                    } else {
                        knb.g("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    h7d.j("route must not be null");
                    break;
                }
                break;
            case 12:
                qz6 qz6Var = (qz6) this.b;
                boolean v = qz6Var.v(qz6Var.v);
                boolean z3 = !v;
                boolean e = qz6Var.v.e();
                rz6 rz6Var = qz6Var.I;
                if (!v) {
                    i07 i07Var2 = rz6Var.x.f;
                    g07 g07Var2 = qz6Var.v;
                    i07Var2.getClass();
                    if (g07Var2 == null) {
                        h7d.j("route must not be null");
                        break;
                    } else {
                        i07.b();
                        k35 c2 = i07.c();
                        if (!(c2.e instanceof wz6)) {
                            knb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            nz3 b3 = c2.d.b(g07Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(g07Var2) || b3 == null || (vz6Var3 = (vz6) b3.b) == null || !vz6Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + g07Var2);
                            } else {
                                ((wz6) c2.e).m(g07Var2.b);
                            }
                        }
                    }
                } else {
                    i07 i07Var3 = rz6Var.x.f;
                    g07 g07Var3 = qz6Var.v;
                    i07Var3.getClass();
                    if (g07Var3 == null) {
                        h7d.j("route must not be null");
                        break;
                    } else {
                        i07.b();
                        k35 c3 = i07.c();
                        if (!(c3.e instanceof wz6)) {
                            knb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            nz3 b4 = c3.d.b(g07Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(g07Var3) || b4 == null || ((vz6Var2 = (vz6) b4.b) != null && !vz6Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + g07Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((wz6) c3.e).n(g07Var3.b);
                            }
                        }
                    }
                }
                qz6Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(rz6Var.x.r.v);
                    for (g07 g07Var4 : DesugarCollections.unmodifiableList(qz6Var.v.v)) {
                        if (unmodifiableList.contains(g07Var4) != z3) {
                            lz6 lz6Var2 = (lz6) rz6Var.x.M.get(g07Var4.c);
                            if (lz6Var2 instanceof qz6) {
                                ((qz6) lz6Var2).w(z3, true);
                            }
                        }
                    }
                }
                tz6 tz6Var2 = rz6Var.x;
                g07 g07Var5 = qz6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(tz6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (g07Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(g07Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((g07) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = tz6Var2.j0 && DesugarCollections.unmodifiableList(tz6Var2.r.v).size() > 1;
                boolean z5 = tz6Var2.j0 && max >= 2;
                if (z4 != z5) {
                    pd9 L = tz6Var2.J.L(0);
                    if (L instanceof nz6) {
                        nz6 nz6Var = (nz6) L;
                        rz6Var.D(z5 ? nz6Var.A : 0, nz6Var.a);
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
                if (((lga) this.b).a.getImageReceiver().y() != null && !((lga) this.b).a.getImageReceiver().y().l0) {
                    ((lga) this.b).a.getImageReceiver().y().I(0, false, false);
                    ((lga) this.b).a.getImageReceiver().y().C(false);
                    break;
                }
                break;
            case 15:
                k11.u((Activity) this.b, pf6.M0(2131744898, null));
                break;
            case 16:
                e3c e3cVar = ((Toolbar) this.b).f0;
                h67 h67Var = e3cVar != null ? e3cVar.b : null;
                if (h67Var != null) {
                    h67Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((r5c) this.b).L0(true);
                break;
        }
    }
}
