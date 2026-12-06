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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        m07 m07Var;
        m07 m07Var2;
        m07 m07Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((h9) this.b).b();
                break;
            case 1:
                dd ddVar = (dd) this.b;
                if (view == ddVar.i && (message = ddVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                ddVar.z.obtainMessage(1, ddVar.b).sendToTarget();
                break;
            case 2:
                m91 m91Var = (m91) this.b;
                p91 p91Var = m91Var.y;
                if (m91Var.n != null && p91Var.H) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < m91Var.d) {
                        n91 n91Var = (n91) m91Var.n.get(b, null);
                        if (n91Var != null) {
                            if (i2 == -1) {
                                i2 = n91Var.h;
                            }
                            i3 = n91Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        p91Var.Q = i2;
                        p91Var.R = i3;
                        p91Var.C0();
                        p91Var.t0();
                        break;
                    }
                }
                break;
            case 3:
                z31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                jg2 jg2Var = (jg2) this.b;
                gw1 gw1Var = jg2Var.q1;
                b32 b32Var = new b32(gw1Var.getParentActivity(), gw1Var, false, false, false, gw1Var.getResourceProvider());
                jg2Var.N1 = b32Var;
                b32Var.Y0(fg6.M0(2131752097, null));
                b32 b32Var2 = jg2Var.N1;
                b32Var2.d3 = new cg2(jg2Var);
                b32Var2.X0(1, false);
                jg2Var.N1.v0();
                jg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                jg2Var.N1.show();
                jg2Var.O1 = new ku(jg2Var, jg2Var.getContext());
                ao aoVar = new ao(jg2Var.getContext(), true, true, true);
                jg2Var.P1 = aoVar;
                aoVar.setTextSize(ul.M(14.0f));
                jg2Var.P1.setText(fg6.M0(2131745210, null));
                jg2Var.P1.setGravity(17);
                ao aoVar2 = jg2Var.P1;
                int i4 = svb.Di;
                qwb.U(aoVar2, i4, jg2Var.H0);
                jg2Var.O1.addView(jg2Var.P1, n0f.e(-1, -2, 17));
                ku kuVar = jg2Var.O1;
                int M = ul.M(0.0f);
                int i5 = svb.d6;
                int w0 = svb.w0(i5, jg2Var.H0);
                int o = qo2.o(svb.w0(i4, jg2Var.H0), 76);
                qwb.R(kuVar, svb.i0(M, M, M, M, w0, o, o), qwb.M(i5), qwb.g(i4, 76), jg2Var.H0);
                jg2Var.O1.setOnClickListener(new uf2(jg2Var, b));
                jg2Var.N1.y2.addView(jg2Var.O1, n0f.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                w34 w34Var = (w34) this.b;
                w44 w44Var = w34Var.G;
                in6 in6Var = new in6(w44Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(w44Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(ul.M(21.0f), 0, ul.M(21.0f), 0);
                ImageView imageView = new ImageView(w44Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, n0f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(w44Var.getContext());
                xg4.u(15.0f, 2131751122, 1, textView, null);
                qwb.X(textView, svb.n5, w44Var.a2);
                textView.setGravity(fg6.a0 ? 5 : 3);
                textView.setTypeface(ul.o());
                linearLayout.addView(textView, n0f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(w44Var.getContext());
                textView2.setText(ul.U2(fg6.M0(2131751121, null)));
                textView2.setTextSize(1, 15.0f);
                qwb.X(textView2, svb.j5, w44Var.a2);
                textView2.setGravity(fg6.a0 ? 5 : 3);
                linearLayout.addView(textView2, n0f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(w44Var.getContext());
                Object obj = w34Var.x;
                if (obj == null) {
                    obj = w44Var.X0;
                }
                textView3.setText(fg6.a0("EmojiSuggestionsUrl", null, 2131751120, obj));
                textView3.setTextSize(1, 15.0f);
                qwb.X(textView3, svb.k5, w44Var.a2);
                textView3.setGravity(fg6.a0 ? 5 : 3);
                linearLayout.addView(textView3, n0f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new t34(this, zArr, in6Var));
                ((qy0) in6Var.a).N = linearLayout;
                in6Var.P0();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((np4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                ih5 ih5Var = (ih5) view;
                boolean z = ih5Var.E;
                vx5 vx5Var = (vx5) this.b;
                if (z) {
                    vx5Var.Z1 = null;
                    vx5Var.V1.l(ih5Var.getUid());
                    vx5Var.K1.b(ih5Var);
                    vx5Var.I0(true);
                    ul.X3(vx5Var.j1);
                    break;
                } else {
                    ih5 ih5Var2 = vx5Var.Z1;
                    if (ih5Var2 != null) {
                        ih5Var2.a();
                    }
                    vx5Var.Z1 = ih5Var;
                    ih5Var.b();
                    break;
                }
            case 8:
                ((w96) this.b).e.callOnClick();
                break;
            case 9:
                ((zz6) this.b).dismiss();
                break;
            case 10:
                c07 c07Var = (c07) this.b;
                k07 k07Var = c07Var.y;
                if (k07Var.N != null) {
                    k07Var.I.removeMessages(2);
                }
                k07Var.N = c07Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) k07Var.O.get(c07Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                c07Var.u(z2);
                c07Var.x.setProgress(i);
                c07Var.v.j(i);
                k07Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                d07 d07Var = (d07) this.b;
                z07 z07Var = d07Var.B.x.f;
                x07 x07Var = d07Var.A;
                z07Var.getClass();
                if (x07Var != null) {
                    z07.b();
                    z35 c = z07.c();
                    if (c.e instanceof n07) {
                        ad3 b2 = c.d.b(x07Var);
                        if (b2 == null || (m07Var = (m07) b2.b) == null || !m07Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((n07) c.e).o(Collections.singletonList(x07Var.b));
                        }
                        d07Var.w.setVisibility(4);
                        d07Var.x.setVisibility(0);
                        break;
                    } else {
                        fpb.c("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    i8d.i("route must not be null");
                    break;
                }
                break;
            case 12:
                h07 h07Var = (h07) this.b;
                boolean v = h07Var.v(h07Var.v);
                boolean z3 = !v;
                boolean e = h07Var.v.e();
                i07 i07Var = h07Var.I;
                if (!v) {
                    z07 z07Var2 = i07Var.x.f;
                    x07 x07Var2 = h07Var.v;
                    z07Var2.getClass();
                    if (x07Var2 == null) {
                        i8d.i("route must not be null");
                        break;
                    } else {
                        z07.b();
                        z35 c2 = z07.c();
                        if (!(c2.e instanceof n07)) {
                            fpb.c("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            ad3 b3 = c2.d.b(x07Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(x07Var2) || b3 == null || (m07Var3 = (m07) b3.b) == null || !m07Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + x07Var2);
                            } else {
                                ((n07) c2.e).m(x07Var2.b);
                            }
                        }
                    }
                } else {
                    z07 z07Var3 = i07Var.x.f;
                    x07 x07Var3 = h07Var.v;
                    z07Var3.getClass();
                    if (x07Var3 == null) {
                        i8d.i("route must not be null");
                        break;
                    } else {
                        z07.b();
                        z35 c3 = z07.c();
                        if (!(c3.e instanceof n07)) {
                            fpb.c("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            ad3 b4 = c3.d.b(x07Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(x07Var3) || b4 == null || ((m07Var2 = (m07) b4.b) != null && !m07Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + x07Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((n07) c3.e).n(x07Var3.b);
                            }
                        }
                    }
                }
                h07Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(i07Var.x.r.v);
                    for (x07 x07Var4 : DesugarCollections.unmodifiableList(h07Var.v.v)) {
                        if (unmodifiableList.contains(x07Var4) != z3) {
                            c07 c07Var2 = (c07) i07Var.x.M.get(x07Var4.c);
                            if (c07Var2 instanceof h07) {
                                ((h07) c07Var2).w(z3, true);
                            }
                        }
                    }
                }
                k07 k07Var2 = i07Var.x;
                x07 x07Var5 = h07Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(k07Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (x07Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(x07Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((x07) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = k07Var2.j0 && DesugarCollections.unmodifiableList(k07Var2.r.v).size() > 1;
                boolean z5 = k07Var2.j0 && max >= 2;
                if (z4 != z5) {
                    ef9 L = k07Var2.J.L(0);
                    if (L instanceof e07) {
                        e07 e07Var = (e07) L;
                        i07Var.D(z5 ? e07Var.A : 0, e07Var.a);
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
                if (((dia) this.b).a.getImageReceiver().y() != null && !((dia) this.b).a.getImageReceiver().y().l0) {
                    ((dia) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((dia) this.b).a.getImageReceiver().y().D(false);
                    break;
                }
                break;
            case 15:
                q11.u((Activity) this.b, fg6.M0(2131744854, null));
                break;
            case 16:
                z4c z4cVar = ((Toolbar) this.b).f0;
                y67 y67Var = z4cVar != null ? z4cVar.b : null;
                if (y67Var != null) {
                    y67Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((l7c) this.b).L0(true);
                break;
        }
    }
}
