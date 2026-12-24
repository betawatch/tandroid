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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        i97 i97Var;
        i97 i97Var2;
        i97 i97Var3;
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
                lb1 lb1Var = (lb1) this.b;
                ob1 ob1Var = lb1Var.y;
                if (lb1Var.n != null && ob1Var.K) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < lb1Var.d) {
                        mb1 mb1Var = (mb1) lb1Var.n.get(b, null);
                        if (mb1Var != null) {
                            if (i2 == -1) {
                                i2 = mb1Var.h;
                            }
                            i3 = mb1Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        ob1Var.T = i2;
                        ob1Var.U = i3;
                        ob1Var.K0();
                        ob1Var.B0();
                        break;
                    }
                }
                break;
            case 3:
                w51.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                cj2 cj2Var = (cj2) this.b;
                yx1 yx1Var = cj2Var.t1;
                a52 a52Var = new a52(yx1Var.getParentActivity(), yx1Var, false, false, false, yx1Var.getResourceProvider());
                cj2Var.Q1 = a52Var;
                a52Var.Y0(xo6.M0(2131752062, null));
                a52 a52Var2 = cj2Var.Q1;
                a52Var2.g3 = new ui2(cj2Var);
                a52Var2.X0(1, false);
                cj2Var.Q1.u0();
                cj2Var.Q1.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                cj2Var.Q1.show();
                cj2Var.R1 = new wga(cj2Var, cj2Var.getContext());
                kp kpVar = new kp(cj2Var.getContext(), true, true, true);
                cj2Var.S1 = kpVar;
                kpVar.setTextSize(cn.M(14.0f));
                cj2Var.S1.setText(xo6.M0(2131745090, null));
                cj2Var.S1.setGravity(17);
                kp kpVar2 = cj2Var.S1;
                int i4 = l8c.xi;
                n9c.U(kpVar2, i4, cj2Var.K0);
                cj2Var.R1.addView(cj2Var.S1, mgf.e(-1, -2, 17));
                wga wgaVar = cj2Var.R1;
                int M = cn.M(0.0f);
                int i5 = l8c.X5;
                int u0 = l8c.u0(i5, cj2Var.K0);
                int p = or2.p(l8c.u0(i4, cj2Var.K0), 76);
                n9c.R(wgaVar, l8c.h0(M, M, M, M, u0, p, p), n9c.M(i5), n9c.g(i4, 76), cj2Var.K0);
                cj2Var.R1.setOnClickListener(new mi2(cj2Var, b));
                cj2Var.Q1.B2.addView(cj2Var.R1, mgf.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                p84 p84Var = (p84) this.b;
                p94 p94Var = p84Var.J;
                fxd fxdVar = new fxd(p94Var.getContext(), (h8c) null);
                LinearLayout linearLayout = new LinearLayout(p94Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
                ImageView imageView = new ImageView(p94Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, mgf.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(p94Var.getContext());
                rl4.u(15.0f, 2131751087, 1, textView, null);
                n9c.X(textView, l8c.h5, p94Var.d2);
                textView.setGravity(xo6.a0 ? 5 : 3);
                textView.setTypeface(cn.o());
                linearLayout.addView(textView, mgf.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(p94Var.getContext());
                textView2.setText(cn.W2(xo6.M0(2131751086, null)));
                textView2.setTextSize(1, 15.0f);
                n9c.X(textView2, l8c.d5, p94Var.d2);
                textView2.setGravity(xo6.a0 ? 5 : 3);
                linearLayout.addView(textView2, mgf.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(p94Var.getContext());
                Object obj = p84Var.x;
                if (obj == null) {
                    obj = p94Var.a1;
                }
                textView3.setText(xo6.a0("EmojiSuggestionsUrl", null, 2131751085, obj));
                textView3.setTextSize(1, 15.0f);
                n9c.X(textView3, l8c.e5, p94Var.d2);
                textView3.setGravity(xo6.a0 ? 5 : 3);
                linearLayout.addView(textView3, mgf.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new m84(this, zArr, fxdVar));
                ((i01) fxdVar.b).Q = linearLayout;
                fxdVar.w1();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((fv4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                lp5 lp5Var = (lp5) view;
                boolean z = lp5Var.H;
                k66 k66Var = (k66) this.b;
                if (z) {
                    k66Var.c2 = null;
                    k66Var.Y1.l(lp5Var.getUid());
                    k66Var.N1.b(lp5Var);
                    k66Var.J0(true);
                    cn.Z3(k66Var.m1);
                    break;
                } else {
                    lp5 lp5Var2 = k66Var.c2;
                    if (lp5Var2 != null) {
                        lp5Var2.a();
                    }
                    k66Var.c2 = lp5Var;
                    lp5Var.b();
                    break;
                }
            case 8:
                ((pi6) this.b).e.callOnClick();
                break;
            case 9:
                ((v87) this.b).dismiss();
                break;
            case 10:
                y87 y87Var = (y87) this.b;
                g97 g97Var = y87Var.y;
                if (g97Var.Q != null) {
                    g97Var.L.removeMessages(2);
                }
                g97Var.Q = y87Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) g97Var.R.get(y87Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                y87Var.u(z2);
                y87Var.x.setProgress(i);
                y87Var.v.j(i);
                g97Var.L.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                z87 z87Var = (z87) this.b;
                v97 v97Var = z87Var.B.x.f;
                t97 t97Var = z87Var.A;
                v97Var.getClass();
                if (t97Var != null) {
                    v97.b();
                    vb5 c = v97.c();
                    if (c.e instanceof j97) {
                        ei3 b2 = c.d.b(t97Var);
                        if (b2 == null || (i97Var = (i97) b2.a) == null || !i97Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((j97) c.e).o(Collections.singletonList(t97Var.b));
                        }
                        z87Var.w.setVisibility(4);
                        z87Var.x.setVisibility(0);
                        break;
                    } else {
                        w5c.h("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    uod.j("route must not be null");
                    break;
                }
                break;
            case 12:
                d97 d97Var = (d97) this.b;
                boolean v = d97Var.v(d97Var.v);
                boolean z3 = !v;
                boolean e = d97Var.v.e();
                e97 e97Var = d97Var.I;
                if (!v) {
                    v97 v97Var2 = e97Var.x.f;
                    t97 t97Var2 = d97Var.v;
                    v97Var2.getClass();
                    if (t97Var2 == null) {
                        uod.j("route must not be null");
                        break;
                    } else {
                        v97.b();
                        vb5 c2 = v97.c();
                        if (!(c2.e instanceof j97)) {
                            w5c.h("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            ei3 b3 = c2.d.b(t97Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(t97Var2) || b3 == null || (i97Var3 = (i97) b3.a) == null || !i97Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + t97Var2);
                            } else {
                                ((j97) c2.e).m(t97Var2.b);
                            }
                        }
                    }
                } else {
                    v97 v97Var3 = e97Var.x.f;
                    t97 t97Var3 = d97Var.v;
                    v97Var3.getClass();
                    if (t97Var3 == null) {
                        uod.j("route must not be null");
                        break;
                    } else {
                        v97.b();
                        vb5 c3 = v97.c();
                        if (!(c3.e instanceof j97)) {
                            w5c.h("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            ei3 b4 = c3.d.b(t97Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(t97Var3) || b4 == null || ((i97Var2 = (i97) b4.a) != null && !i97Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + t97Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((j97) c3.e).n(t97Var3.b);
                            }
                        }
                    }
                }
                d97Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(e97Var.x.r.v);
                    for (t97 t97Var4 : DesugarCollections.unmodifiableList(d97Var.v.v)) {
                        if (unmodifiableList.contains(t97Var4) != z3) {
                            y87 y87Var2 = (y87) e97Var.x.P.get(t97Var4.c);
                            if (y87Var2 instanceof d97) {
                                ((d97) y87Var2).w(z3, true);
                            }
                        }
                    }
                }
                g97 g97Var2 = e97Var.x;
                t97 t97Var5 = d97Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(g97Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (t97Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(t97Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((t97) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = g97Var2.m0 && DesugarCollections.unmodifiableList(g97Var2.r.v).size() > 1;
                boolean z5 = g97Var2.m0 && max >= 2;
                if (z4 != z5) {
                    vp9 N = g97Var2.M.N(0);
                    if (N instanceof a97) {
                        a97 a97Var = (a97) N;
                        e97Var.D(z5 ? a97Var.A : 0, a97Var.a);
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
                if (((vta) this.b).a.getImageReceiver().x() != null && !((vta) this.b).a.getImageReceiver().x().m0) {
                    ((vta) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((vta) this.b).a.getImageReceiver().x().D(false);
                    break;
                }
                break;
            case 15:
                m31.u((Activity) this.b, xo6.M0(2131744705, null));
                break;
            case 16:
                eic eicVar = ((Toolbar) this.b).i0;
                uf7 uf7Var = eicVar != null ? eicVar.b : null;
                if (uf7Var != null) {
                    uf7Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((qkc) this.b).T0(true);
                break;
        }
    }
}
