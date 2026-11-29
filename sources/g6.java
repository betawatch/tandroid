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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        wx6 wx6Var;
        wx6 wx6Var2;
        wx6 wx6Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((f9) this.b).b();
                break;
            case 1:
                td tdVar = (td) this.b;
                if (view == tdVar.i && (message = tdVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                tdVar.z.obtainMessage(1, tdVar.b).sendToTarget();
                break;
            case 2:
                j91 j91Var = (j91) this.b;
                m91 m91Var = j91Var.y;
                if (j91Var.n != null && m91Var.H) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < j91Var.d) {
                        k91 k91Var = (k91) j91Var.n.get(b, null);
                        if (k91Var != null) {
                            if (i2 == -1) {
                                i2 = k91Var.h;
                            }
                            i3 = k91Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        m91Var.Q = i2;
                        m91Var.R = i3;
                        m91Var.C0();
                        m91Var.t0();
                        break;
                    }
                }
                break;
            case 3:
                v31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                uf2 uf2Var = (uf2) this.b;
                zv1 zv1Var = uf2Var.u1;
                o22 o22Var = new o22(zv1Var.getParentActivity(), zv1Var, false, false, false, zv1Var.getResourceProvider());
                uf2Var.R1 = o22Var;
                o22Var.n = true;
                o22Var.w1(nd6.M0(2131752072, null));
                o22 o22Var2 = uf2Var.R1;
                o22Var2.W3 = new nf2(uf2Var);
                o22Var2.u1(1, false);
                uf2Var.R1.a1();
                uf2Var.R1.d2.getClass();
                ChatAttachAlertPhotoLayout.i0();
                uf2Var.R1.show();
                uf2Var.S1 = new su(uf2Var, uf2Var.getContext());
                jo joVar = new jo(uf2Var.getContext(), true, true, true);
                uf2Var.T1 = joVar;
                joVar.setTextSize(hm.L(14.0f));
                uf2Var.T1.setText(nd6.M0(2131745233, null));
                uf2Var.T1.setGravity(17);
                jo joVar2 = uf2Var.T1;
                int i4 = brb.Fi;
                asb.U(joVar2, i4, uf2Var.J0);
                uf2Var.S1.addView(uf2Var.T1, dve.e(-1, -2, 17));
                su suVar = uf2Var.S1;
                int L = hm.L(0.0f);
                int i5 = brb.d6;
                int v0 = brb.v0(i5, uf2Var.J0);
                int p = co2.p(brb.v0(i4, uf2Var.J0), 76);
                asb.R(suVar, brb.i0(L, L, L, L, v0, p, p), asb.M(i5), asb.g(i4, 76), uf2Var.J0);
                uf2Var.S1.setOnClickListener(new ff2(uf2Var, b));
                uf2Var.R1.o3.addView(uf2Var.S1, dve.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                t24 t24Var = (t24) this.b;
                t34 t34Var = t24Var.G;
                jcd jcdVar = new jcd(t34Var.getContext(), (wqb) null);
                LinearLayout linearLayout = new LinearLayout(t34Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(hm.L(21.0f), 0, hm.L(21.0f), 0);
                ImageView imageView = new ImageView(t34Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, dve.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(t34Var.getContext());
                te4.u(15.0f, 2131751097, 1, textView, null);
                asb.X(textView, brb.n5, t34Var.a2);
                textView.setGravity(nd6.a0 ? 5 : 3);
                textView.setTypeface(hm.o());
                linearLayout.addView(textView, dve.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(t34Var.getContext());
                textView2.setText(hm.S2(nd6.M0(2131751096, null)));
                textView2.setTextSize(1, 15.0f);
                asb.X(textView2, brb.j5, t34Var.a2);
                textView2.setGravity(nd6.a0 ? 5 : 3);
                linearLayout.addView(textView2, dve.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(t34Var.getContext());
                Object obj = t24Var.x;
                if (obj == null) {
                    obj = t34Var.X0;
                }
                textView3.setText(nd6.a0("EmojiSuggestionsUrl", null, 2131751095, obj));
                textView3.setTextSize(1, 15.0f);
                asb.X(textView3, brb.k5, t34Var.a2);
                textView3.setGravity(nd6.a0 ? 5 : 3);
                linearLayout.addView(textView3, dve.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new q24(this, zArr, jcdVar));
                ((my0) jcdVar.b).O = linearLayout;
                jcdVar.p1();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((mn4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                te5 te5Var = (te5) view;
                boolean z = te5Var.E;
                gv5 gv5Var = (gv5) this.b;
                if (z) {
                    gv5Var.d2 = null;
                    gv5Var.Z1.l(te5Var.getUid());
                    gv5Var.O1.b(te5Var);
                    gv5Var.O0(true);
                    hm.V3(gv5Var.n1);
                    break;
                } else {
                    te5 te5Var2 = gv5Var.d2;
                    if (te5Var2 != null) {
                        te5Var2.a();
                    }
                    gv5Var.d2 = te5Var;
                    te5Var.b();
                    break;
                }
            case 8:
                ((g76) this.b).e.callOnClick();
                break;
            case 9:
                ((jx6) this.b).dismiss();
                break;
            case 10:
                mx6 mx6Var = (mx6) this.b;
                ux6 ux6Var = mx6Var.y;
                if (ux6Var.N != null) {
                    ux6Var.I.removeMessages(2);
                }
                ux6Var.N = mx6Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) ux6Var.O.get(mx6Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                mx6Var.u(z2);
                mx6Var.x.setProgress(i);
                mx6Var.v.j(i);
                ux6Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                nx6 nx6Var = (nx6) this.b;
                iy6 iy6Var = nx6Var.B.x.f;
                gy6 gy6Var = nx6Var.A;
                iy6Var.getClass();
                if (gy6Var != null) {
                    iy6.b();
                    t15 c = iy6.c();
                    if (c.e instanceof xx6) {
                        ci4 b2 = c.d.b(gy6Var);
                        if (b2 == null || (wx6Var = (wx6) b2.b) == null || !wx6Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((xx6) c.e).o(Collections.singletonList(gy6Var.b));
                        }
                        nx6Var.w.setVisibility(4);
                        nx6Var.x.setVisibility(0);
                        break;
                    } else {
                        okb.g("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    w3d.j("route must not be null");
                    break;
                }
                break;
            case 12:
                rx6 rx6Var = (rx6) this.b;
                boolean v = rx6Var.v(rx6Var.v);
                boolean z3 = !v;
                boolean e = rx6Var.v.e();
                sx6 sx6Var = rx6Var.I;
                if (!v) {
                    iy6 iy6Var2 = sx6Var.x.f;
                    gy6 gy6Var2 = rx6Var.v;
                    iy6Var2.getClass();
                    if (gy6Var2 == null) {
                        w3d.j("route must not be null");
                        break;
                    } else {
                        iy6.b();
                        t15 c2 = iy6.c();
                        if (!(c2.e instanceof xx6)) {
                            okb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            ci4 b3 = c2.d.b(gy6Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(gy6Var2) || b3 == null || (wx6Var3 = (wx6) b3.b) == null || !wx6Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + gy6Var2);
                            } else {
                                ((xx6) c2.e).m(gy6Var2.b);
                            }
                        }
                    }
                } else {
                    iy6 iy6Var3 = sx6Var.x.f;
                    gy6 gy6Var3 = rx6Var.v;
                    iy6Var3.getClass();
                    if (gy6Var3 == null) {
                        w3d.j("route must not be null");
                        break;
                    } else {
                        iy6.b();
                        t15 c3 = iy6.c();
                        if (!(c3.e instanceof xx6)) {
                            okb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            ci4 b4 = c3.d.b(gy6Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(gy6Var3) || b4 == null || ((wx6Var2 = (wx6) b4.b) != null && !wx6Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + gy6Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((xx6) c3.e).n(gy6Var3.b);
                            }
                        }
                    }
                }
                rx6Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(sx6Var.x.r.v);
                    for (gy6 gy6Var4 : DesugarCollections.unmodifiableList(rx6Var.v.v)) {
                        if (unmodifiableList.contains(gy6Var4) != z3) {
                            mx6 mx6Var2 = (mx6) sx6Var.x.M.get(gy6Var4.c);
                            if (mx6Var2 instanceof rx6) {
                                ((rx6) mx6Var2).w(z3, true);
                            }
                        }
                    }
                }
                ux6 ux6Var2 = sx6Var.x;
                gy6 gy6Var5 = rx6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(ux6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (gy6Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(gy6Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((gy6) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = ux6Var2.j0 && DesugarCollections.unmodifiableList(ux6Var2.r.v).size() > 1;
                boolean z5 = ux6Var2.j0 && max >= 2;
                if (z4 != z5) {
                    xa9 L2 = ux6Var2.J.L(0);
                    if (L2 instanceof ox6) {
                        ox6 ox6Var = (ox6) L2;
                        sx6Var.D(z5 ? ox6Var.A : 0, ox6Var.a);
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
                if (((rda) this.b).a.getImageReceiver().y() != null && !((rda) this.b).a.getImageReceiver().y().l0) {
                    ((rda) this.b).a.getImageReceiver().y().I(0, false, false);
                    ((rda) this.b).a.getImageReceiver().y().C(false);
                    break;
                }
                break;
            case 15:
                m11.u((Activity) this.b, nd6.M0(2131744880, null));
                break;
            case 16:
                f0c f0cVar = ((Toolbar) this.b).f0;
                h47 h47Var = f0cVar != null ? f0cVar.b : null;
                if (h47Var != null) {
                    h47Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((u2c) this.b).L0(true);
                break;
        }
    }
}
