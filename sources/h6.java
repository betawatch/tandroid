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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener;
        b97 b97Var;
        b97 b97Var2;
        b97 b97Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((i9) this.b).b();
                break;
            case 1:
                fe feVar = (fe) this.b;
                if (view == feVar.i && (message = feVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                feVar.z.obtainMessage(1, feVar.b).sendToTarget();
                break;
            case 2:
                fb1 fb1Var = (fb1) this.b;
                ib1 ib1Var = fb1Var.y;
                if (fb1Var.n != null && ib1Var.K) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < fb1Var.d) {
                        gb1 gb1Var = (gb1) fb1Var.n.get(b, null);
                        if (gb1Var != null) {
                            if (i2 == -1) {
                                i2 = gb1Var.h;
                            }
                            i3 = gb1Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        ib1Var.T = i2;
                        ib1Var.U = i3;
                        ib1Var.K0();
                        ib1Var.B0();
                        break;
                    }
                }
                break;
            case 3:
                q51.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                ti2 ti2Var = (ti2) this.b;
                rx1 rx1Var = ti2Var.t1;
                t42 t42Var = new t42(rx1Var.getParentActivity(), rx1Var, false, false, false, rx1Var.getResourceProvider());
                ti2Var.Q1 = t42Var;
                t42Var.Y0(qo6.M0(2131752062, null));
                t42 t42Var2 = ti2Var.Q1;
                t42Var2.g3 = new li2(ti2Var);
                t42Var2.X0(1, false);
                ti2Var.Q1.v0();
                ti2Var.Q1.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                ti2Var.Q1.show();
                ti2Var.R1 = new pga(ti2Var, ti2Var.getContext());
                ip ipVar = new ip(ti2Var.getContext(), true, true, true);
                ti2Var.S1 = ipVar;
                ipVar.setTextSize(an.M(14.0f));
                ti2Var.S1.setText(qo6.M0(2131745093, null));
                ti2Var.S1.setGravity(17);
                ip ipVar2 = ti2Var.S1;
                int i4 = ord.xi;
                qsd.U(ipVar2, i4, ti2Var.K0);
                ti2Var.R1.addView(ti2Var.S1, tzg.e(-1, -2, 17));
                pga pgaVar = ti2Var.R1;
                int M = an.M(0.0f);
                int i5 = ord.X5;
                int u0 = ord.u0(i5, ti2Var.K0);
                int p = gr2.p(ord.u0(i4, ti2Var.K0), 76);
                qsd.R(pgaVar, ord.h0(M, M, M, M, u0, p, p), qsd.M(i5), qsd.g(i4, 76), ti2Var.K0);
                ti2Var.R1.setOnClickListener(new di2(ti2Var, b));
                ti2Var.Q1.B2.addView(ti2Var.R1, tzg.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                j84 j84Var = (j84) this.b;
                j94 j94Var = j84Var.J;
                mgf mgfVar = new mgf(j94Var.getContext(), (krd) null);
                LinearLayout linearLayout = new LinearLayout(j94Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
                ImageView imageView = new ImageView(j94Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, tzg.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(j94Var.getContext());
                kl4.u(15.0f, 2131751087, 1, textView, null);
                qsd.X(textView, ord.h5, j94Var.d2);
                textView.setGravity(qo6.a0 ? 5 : 3);
                textView.setTypeface(an.o());
                linearLayout.addView(textView, tzg.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(j94Var.getContext());
                textView2.setText(an.X2(qo6.M0(2131751086, null)));
                textView2.setTextSize(1, 15.0f);
                qsd.X(textView2, ord.d5, j94Var.d2);
                textView2.setGravity(qo6.a0 ? 5 : 3);
                linearLayout.addView(textView2, tzg.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(j94Var.getContext());
                Object obj = j84Var.x;
                if (obj == null) {
                    obj = j94Var.a1;
                }
                textView3.setText(qo6.a0("EmojiSuggestionsUrl", null, 2131751085, obj));
                textView3.setTextSize(1, 15.0f);
                qsd.X(textView3, ord.e5, j94Var.d2);
                textView3.setGravity(qo6.a0 ? 5 : 3);
                linearLayout.addView(textView3, tzg.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new g84(this, zArr, mgfVar));
                ((d01) mgfVar.b).Q = linearLayout;
                mgfVar.c1();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((zu4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                cp5 cp5Var = (cp5) view;
                boolean z = cp5Var.H;
                c66 c66Var = (c66) this.b;
                if (z) {
                    c66Var.c2 = null;
                    c66Var.Y1.l(cp5Var.getUid());
                    c66Var.N1.b(cp5Var);
                    c66Var.J0(true);
                    an.a4(c66Var.m1);
                    break;
                } else {
                    cp5 cp5Var2 = c66Var.c2;
                    if (cp5Var2 != null) {
                        cp5Var2.a();
                    }
                    c66Var.c2 = cp5Var;
                    cp5Var.b();
                    break;
                }
            case 8:
                ((ji6) this.b).e.callOnClick();
                break;
            case 9:
                ((o87) this.b).dismiss();
                break;
            case 10:
                r87 r87Var = (r87) this.b;
                z87 z87Var = r87Var.y;
                if (z87Var.Q != null) {
                    z87Var.L.removeMessages(2);
                }
                z87Var.Q = r87Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) z87Var.R.get(r87Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                r87Var.u(z2);
                r87Var.x.setProgress(i);
                r87Var.v.j(i);
                z87Var.L.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                s87 s87Var = (s87) this.b;
                n97 n97Var = s87Var.B.x.f;
                l97 l97Var = s87Var.A;
                n97Var.getClass();
                if (l97Var != null) {
                    n97.b();
                    pb5 c = n97.c();
                    if (c.e instanceof c97) {
                        bl3 b2 = c.d.b(l97Var);
                        if (b2 == null || (b97Var = (b97) b2.b) == null || !b97Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((c97) c.e).o(Collections.singletonList(l97Var.b));
                        }
                        s87Var.w.setVisibility(4);
                        s87Var.x.setVisibility(0);
                        break;
                    } else {
                        dld.b("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    yaf.i("route must not be null");
                    break;
                }
                break;
            case 12:
                w87 w87Var = (w87) this.b;
                boolean v = w87Var.v(w87Var.v);
                boolean z3 = !v;
                boolean e = w87Var.v.e();
                x87 x87Var = w87Var.I;
                if (!v) {
                    n97 n97Var2 = x87Var.x.f;
                    l97 l97Var2 = w87Var.v;
                    n97Var2.getClass();
                    if (l97Var2 == null) {
                        yaf.i("route must not be null");
                        break;
                    } else {
                        n97.b();
                        pb5 c2 = n97.c();
                        if (!(c2.e instanceof c97)) {
                            dld.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            bl3 b3 = c2.d.b(l97Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(l97Var2) || b3 == null || (b97Var3 = (b97) b3.b) == null || !b97Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + l97Var2);
                            } else {
                                ((c97) c2.e).m(l97Var2.b);
                            }
                        }
                    }
                } else {
                    n97 n97Var3 = x87Var.x.f;
                    l97 l97Var3 = w87Var.v;
                    n97Var3.getClass();
                    if (l97Var3 == null) {
                        yaf.i("route must not be null");
                        break;
                    } else {
                        n97.b();
                        pb5 c3 = n97.c();
                        if (!(c3.e instanceof c97)) {
                            dld.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            bl3 b4 = c3.d.b(l97Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(l97Var3) || b4 == null || ((b97Var2 = (b97) b4.b) != null && !b97Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + l97Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((c97) c3.e).n(l97Var3.b);
                            }
                        }
                    }
                }
                w87Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(x87Var.x.r.v);
                    for (l97 l97Var4 : DesugarCollections.unmodifiableList(w87Var.v.v)) {
                        if (unmodifiableList.contains(l97Var4) != z3) {
                            r87 r87Var2 = (r87) x87Var.x.P.get(l97Var4.c);
                            if (r87Var2 instanceof w87) {
                                ((w87) r87Var2).w(z3, true);
                            }
                        }
                    }
                }
                z87 z87Var2 = x87Var.x;
                l97 l97Var5 = w87Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(z87Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (l97Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(l97Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((l97) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = z87Var2.m0 && DesugarCollections.unmodifiableList(z87Var2.r.v).size() > 1;
                boolean z5 = z87Var2.m0 && max >= 2;
                if (z4 != z5) {
                    pp9 N = z87Var2.M.N(0);
                    if (N instanceof t87) {
                        t87 t87Var = (t87) N;
                        x87Var.D(z5 ? t87Var.A : 0, t87Var.a);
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
                if (((ota) this.b).a.getImageReceiver().x() != null && !((ota) this.b).a.getImageReceiver().x().m0) {
                    ((ota) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((ota) this.b).a.getImageReceiver().x().D(false);
                    break;
                }
                break;
            case 15:
                g31.u((Activity) this.b, qo6.M0(2131744708, null));
                break;
            case 16:
                h1e h1eVar = ((Toolbar) this.b).i0;
                lf7 lf7Var = h1eVar != null ? h1eVar.b : null;
                if (lf7Var != null) {
                    lf7Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((u3e) this.b).T0(true);
                break;
        }
    }
}
