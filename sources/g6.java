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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        k37 k37Var;
        k37 k37Var2;
        k37 k37Var3;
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
                ba1 ba1Var = (ba1) this.b;
                ea1 ea1Var = ba1Var.y;
                if (ba1Var.n != null && ea1Var.K) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < ba1Var.d) {
                        ca1 ca1Var = (ca1) ba1Var.n.get(b, null);
                        if (ca1Var != null) {
                            if (i2 == -1) {
                                i2 = ca1Var.h;
                            }
                            i3 = ca1Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        ea1Var.T = i2;
                        ea1Var.U = i3;
                        ea1Var.K0();
                        ea1Var.B0();
                        break;
                    }
                }
                break;
            case 3:
                o41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                ig2 ig2Var = (ig2) this.b;
                yv1 yv1Var = ig2Var.t1;
                w22 w22Var = new w22(yv1Var.getParentActivity(), yv1Var, false, false, false, yv1Var.getResourceProvider());
                ig2Var.Q1 = w22Var;
                w22Var.Y0(fj6.M0(2131752062, null));
                w22 w22Var2 = ig2Var.Q1;
                w22Var2.g3 = new j75((Object) ig2Var, (byte) 23);
                w22Var2.X0(1, false);
                ig2Var.Q1.v0();
                ig2Var.Q1.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                ig2Var.Q1.show();
                ig2Var.R1 = new p8a(ig2Var, ig2Var.getContext());
                vo voVar = new vo(ig2Var.getContext(), true, true, true);
                ig2Var.S1 = voVar;
                voVar.setTextSize(nm.M(14.0f));
                ig2Var.S1.setText(fj6.M0(2131745060, null));
                ig2Var.S1.setGravity(17);
                vo voVar2 = ig2Var.S1;
                int i4 = yle.xi;
                ane.U(voVar2, i4, ig2Var.K0);
                ig2Var.R1.addView(ig2Var.S1, euh.e(-1, -2, 17));
                p8a p8aVar = ig2Var.R1;
                int M = nm.M(0.0f);
                int i5 = yle.X5;
                int u0 = yle.u0(i5, ig2Var.K0);
                int p = so2.p(yle.u0(i4, ig2Var.K0), 76);
                ane.R(p8aVar, yle.h0(M, M, M, M, u0, p, p), ane.M(i5), ane.g(i4, 76), ig2Var.K0);
                ig2Var.R1.setOnClickListener(new vf2(ig2Var, b));
                ig2Var.Q1.B2.addView(ig2Var.R1, euh.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                v44 v44Var = (v44) this.b;
                u54 u54Var = v44Var.J;
                j75 j75Var = new j75(u54Var.getContext(), (ule) null);
                LinearLayout linearLayout = new LinearLayout(u54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
                ImageView imageView = new ImageView(u54Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, euh.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(u54Var.getContext());
                sh4.u(15.0f, 2131751087, 1, textView, null);
                ane.X(textView, yle.h5, u54Var.d2);
                textView.setGravity(fj6.a0 ? 5 : 3);
                textView.setTypeface(nm.o());
                linearLayout.addView(textView, euh.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(u54Var.getContext());
                textView2.setText(nm.X2(fj6.M0(2131751086, null)));
                textView2.setTextSize(1, 15.0f);
                ane.X(textView2, yle.d5, u54Var.d2);
                textView2.setGravity(fj6.a0 ? 5 : 3);
                linearLayout.addView(textView2, euh.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(u54Var.getContext());
                Object obj = v44Var.x;
                if (obj == null) {
                    obj = u54Var.a1;
                }
                textView3.setText(fj6.a0("EmojiSuggestionsUrl", null, 2131751085, obj));
                textView3.setTextSize(1, 15.0f);
                ane.X(textView3, yle.e5, u54Var.d2);
                textView3.setGravity(fj6.a0 ? 5 : 3);
                linearLayout.addView(textView3, euh.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new s44(this, zArr, j75Var));
                ((dz0) j75Var.b).Q = linearLayout;
                j75Var.P();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((cr4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                rj5 rj5Var = (rj5) view;
                boolean z = rj5Var.H;
                l06 l06Var = (l06) this.b;
                if (z) {
                    l06Var.c2 = null;
                    l06Var.Y1.l(rj5Var.getUid());
                    l06Var.N1.b(rj5Var);
                    l06Var.J0(true);
                    nm.a4(l06Var.m1);
                    break;
                } else {
                    rj5 rj5Var2 = l06Var.c2;
                    if (rj5Var2 != null) {
                        rj5Var2.a();
                    }
                    l06Var.c2 = rj5Var;
                    rj5Var.b();
                    break;
                }
            case 8:
                lb lbVar = (lb) view.getParent();
                ArrayList arrayList = new ArrayList();
                arrayList.add(lbVar.getCurrentChannel());
                kb6 kb6Var = (kb6) ((vc) this.b).d;
                int i6 = kb6.Q2;
                kb6Var.k1(arrayList);
                break;
            case 9:
                ((jc6) this.b).e.callOnClick();
                break;
            case 10:
                ((x27) this.b).dismiss();
                break;
            case 11:
                a37 a37Var = (a37) this.b;
                i37 i37Var = a37Var.y;
                if (i37Var.Q != null) {
                    i37Var.L.removeMessages(2);
                }
                i37Var.Q = a37Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) i37Var.R.get(a37Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                a37Var.u(z2);
                a37Var.x.setProgress(i);
                a37Var.v.j(i);
                i37Var.L.sendEmptyMessageDelayed(2, 500L);
                break;
            case 12:
                b37 b37Var = (b37) this.b;
                x37 x37Var = b37Var.B.x.f;
                v37 v37Var = b37Var.A;
                x37Var.getClass();
                if (v37Var != null) {
                    x37.b();
                    n75 c = x37.c();
                    if (c.e instanceof l37) {
                        nk4 b2 = c.d.b(v37Var);
                        if (b2 == null || (k37Var = (k37) b2.a) == null || !k37Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((l37) c.e).o(Collections.singletonList(v37Var.b));
                        }
                        b37Var.w.setVisibility(4);
                        b37Var.x.setVisibility(0);
                        break;
                    } else {
                        rfe.b("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    i3g.j("route must not be null");
                    break;
                }
                break;
            case 13:
                f37 f37Var = (f37) this.b;
                boolean v = f37Var.v(f37Var.v);
                boolean z3 = !v;
                boolean e = f37Var.v.e();
                g37 g37Var = f37Var.I;
                if (!v) {
                    x37 x37Var2 = g37Var.x.f;
                    v37 v37Var2 = f37Var.v;
                    x37Var2.getClass();
                    if (v37Var2 == null) {
                        i3g.j("route must not be null");
                        break;
                    } else {
                        x37.b();
                        n75 c2 = x37.c();
                        if (!(c2.e instanceof l37)) {
                            rfe.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            nk4 b3 = c2.d.b(v37Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(v37Var2) || b3 == null || (k37Var3 = (k37) b3.a) == null || !k37Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + v37Var2);
                            } else {
                                ((l37) c2.e).m(v37Var2.b);
                            }
                        }
                    }
                } else {
                    x37 x37Var3 = g37Var.x.f;
                    v37 v37Var3 = f37Var.v;
                    x37Var3.getClass();
                    if (v37Var3 == null) {
                        i3g.j("route must not be null");
                        break;
                    } else {
                        x37.b();
                        n75 c3 = x37.c();
                        if (!(c3.e instanceof l37)) {
                            rfe.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            nk4 b4 = c3.d.b(v37Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(v37Var3) || b4 == null || ((k37Var2 = (k37) b4.a) != null && !k37Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + v37Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((l37) c3.e).n(v37Var3.b);
                            }
                        }
                    }
                }
                f37Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(g37Var.x.r.v);
                    for (v37 v37Var4 : DesugarCollections.unmodifiableList(f37Var.v.v)) {
                        if (unmodifiableList.contains(v37Var4) != z3) {
                            a37 a37Var2 = (a37) g37Var.x.P.get(v37Var4.c);
                            if (a37Var2 instanceof f37) {
                                ((f37) a37Var2).w(z3, true);
                            }
                        }
                    }
                }
                i37 i37Var2 = g37Var.x;
                v37 v37Var5 = f37Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(i37Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (v37Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(v37Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((v37) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = i37Var2.m0 && DesugarCollections.unmodifiableList(i37Var2.r.v).size() > 1;
                boolean z5 = i37Var2.m0 && max >= 2;
                if (z4 != z5) {
                    ci9 N = i37Var2.M.N(0);
                    if (N instanceof c37) {
                        c37 c37Var = (c37) N;
                        g37Var.D(z5 ? c37Var.A : 0, c37Var.a);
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
                lc9 lc9Var = ((fja) this.b).m1;
                if (!lc9Var.b() && lc9Var.getAnimatedDrawable() != null) {
                    lc9Var.getAnimatedDrawable().I(40);
                    lc9Var.d();
                    break;
                }
                break;
            case 16:
                if (((zka) this.b).a.getImageReceiver().x() != null && !((zka) this.b).a.getImageReceiver().x().m0) {
                    ((zka) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((zka) this.b).a.getImageReceiver().x().D(false);
                    break;
                }
                break;
            case 17:
                f21.u((Activity) this.b, fj6.M0(2131744675, null));
                break;
            case 18:
                ive iveVar = ((Toolbar) this.b).i0;
                t97 t97Var = iveVar != null ? iveVar.b : null;
                if (t97Var != null) {
                    t97Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((xxe) this.b).T0(true);
                break;
        }
    }
}
