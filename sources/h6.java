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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        n87 n87Var;
        n87 n87Var2;
        n87 n87Var3;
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
                eb1 eb1Var = (eb1) this.b;
                hb1 hb1Var = eb1Var.y;
                if (eb1Var.n != null && hb1Var.K) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < eb1Var.d) {
                        fb1 fb1Var = (fb1) eb1Var.n.get(b, null);
                        if (fb1Var != null) {
                            if (i2 == -1) {
                                i2 = fb1Var.h;
                            }
                            i3 = fb1Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        hb1Var.T = i2;
                        hb1Var.U = i3;
                        hb1Var.K0();
                        hb1Var.B0();
                        break;
                    }
                }
                break;
            case 3:
                p51.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                si2 si2Var = (si2) this.b;
                qx1 qx1Var = si2Var.t1;
                s42 s42Var = new s42(qx1Var.getParentActivity(), qx1Var, false, false, false, qx1Var.getResourceProvider());
                si2Var.Q1 = s42Var;
                s42Var.Y0(oo6.M0(2131752062, null));
                s42 s42Var2 = si2Var.Q1;
                s42Var2.g3 = new ki2(si2Var);
                s42Var2.X0(1, false);
                si2Var.Q1.v0();
                si2Var.Q1.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                si2Var.Q1.show();
                si2Var.R1 = new qfa(si2Var, si2Var.getContext());
                ip ipVar = new ip(si2Var.getContext(), true, true, true);
                si2Var.S1 = ipVar;
                ipVar.setTextSize(an.M(14.0f));
                si2Var.S1.setText(oo6.M0(2131745093, null));
                si2Var.S1.setGravity(17);
                ip ipVar2 = si2Var.S1;
                int i4 = fqd.xi;
                hrd.U(ipVar2, i4, si2Var.K0);
                si2Var.R1.addView(si2Var.S1, hyg.e(-1, -2, 17));
                qfa qfaVar = si2Var.R1;
                int M = an.M(0.0f);
                int i5 = fqd.X5;
                int u0 = fqd.u0(i5, si2Var.K0);
                int p = fr2.p(fqd.u0(i4, si2Var.K0), 76);
                hrd.R(qfaVar, fqd.h0(M, M, M, M, u0, p, p), hrd.M(i5), hrd.g(i4, 76), si2Var.K0);
                si2Var.R1.setOnClickListener(new ci2(si2Var, b));
                si2Var.Q1.B2.addView(si2Var.R1, hyg.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                i84 i84Var = (i84) this.b;
                i94 i94Var = i84Var.J;
                xef xefVar = new xef(i94Var.getContext(), (bqd) null);
                LinearLayout linearLayout = new LinearLayout(i94Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
                ImageView imageView = new ImageView(i94Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, hyg.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(i94Var.getContext());
                jl4.u(15.0f, 2131751087, 1, textView, null);
                hrd.X(textView, fqd.h5, i94Var.d2);
                textView.setGravity(oo6.a0 ? 5 : 3);
                textView.setTypeface(an.o());
                linearLayout.addView(textView, hyg.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(i94Var.getContext());
                textView2.setText(an.X2(oo6.M0(2131751086, null)));
                textView2.setTextSize(1, 15.0f);
                hrd.X(textView2, fqd.d5, i94Var.d2);
                textView2.setGravity(oo6.a0 ? 5 : 3);
                linearLayout.addView(textView2, hyg.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(i94Var.getContext());
                Object obj = i84Var.x;
                if (obj == null) {
                    obj = i94Var.a1;
                }
                textView3.setText(oo6.a0("EmojiSuggestionsUrl", null, 2131751085, obj));
                textView3.setTextSize(1, 15.0f);
                hrd.X(textView3, fqd.e5, i94Var.d2);
                textView3.setGravity(oo6.a0 ? 5 : 3);
                linearLayout.addView(textView3, hyg.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new f84(this, zArr, xefVar));
                ((d01) xefVar.b).Q = linearLayout;
                xefVar.b1();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((yu4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                ap5 ap5Var = (ap5) view;
                boolean z = ap5Var.H;
                a66 a66Var = (a66) this.b;
                if (z) {
                    a66Var.c2 = null;
                    a66Var.Y1.l(ap5Var.getUid());
                    a66Var.N1.b(ap5Var);
                    a66Var.J0(true);
                    an.a4(a66Var.m1);
                    break;
                } else {
                    ap5 ap5Var2 = a66Var.c2;
                    if (ap5Var2 != null) {
                        ap5Var2.a();
                    }
                    a66Var.c2 = ap5Var;
                    ap5Var.b();
                    break;
                }
            case 8:
                ((hi6) this.b).e.callOnClick();
                break;
            case 9:
                ((a87) this.b).dismiss();
                break;
            case 10:
                d87 d87Var = (d87) this.b;
                l87 l87Var = d87Var.y;
                if (l87Var.Q != null) {
                    l87Var.L.removeMessages(2);
                }
                l87Var.Q = d87Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) l87Var.R.get(d87Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                d87Var.u(z2);
                d87Var.x.setProgress(i);
                d87Var.v.j(i);
                l87Var.L.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                e87 e87Var = (e87) this.b;
                z87 z87Var = e87Var.B.x.f;
                x87 x87Var = e87Var.A;
                z87Var.getClass();
                if (x87Var != null) {
                    z87.b();
                    ob5 c = z87.c();
                    if (c.e instanceof o87) {
                        al3 b2 = c.d.b(x87Var);
                        if (b2 == null || (n87Var = (n87) b2.b) == null || !n87Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((o87) c.e).o(Collections.singletonList(x87Var.b));
                        }
                        e87Var.w.setVisibility(4);
                        e87Var.x.setVisibility(0);
                        break;
                    } else {
                        ujd.b("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    j9f.i("route must not be null");
                    break;
                }
                break;
            case 12:
                i87 i87Var = (i87) this.b;
                boolean v = i87Var.v(i87Var.v);
                boolean z3 = !v;
                boolean e = i87Var.v.e();
                j87 j87Var = i87Var.I;
                if (!v) {
                    z87 z87Var2 = j87Var.x.f;
                    x87 x87Var2 = i87Var.v;
                    z87Var2.getClass();
                    if (x87Var2 == null) {
                        j9f.i("route must not be null");
                        break;
                    } else {
                        z87.b();
                        ob5 c2 = z87.c();
                        if (!(c2.e instanceof o87)) {
                            ujd.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            al3 b3 = c2.d.b(x87Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(x87Var2) || b3 == null || (n87Var3 = (n87) b3.b) == null || !n87Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + x87Var2);
                            } else {
                                ((o87) c2.e).m(x87Var2.b);
                            }
                        }
                    }
                } else {
                    z87 z87Var3 = j87Var.x.f;
                    x87 x87Var3 = i87Var.v;
                    z87Var3.getClass();
                    if (x87Var3 == null) {
                        j9f.i("route must not be null");
                        break;
                    } else {
                        z87.b();
                        ob5 c3 = z87.c();
                        if (!(c3.e instanceof o87)) {
                            ujd.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            al3 b4 = c3.d.b(x87Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(x87Var3) || b4 == null || ((n87Var2 = (n87) b4.b) != null && !n87Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + x87Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((o87) c3.e).n(x87Var3.b);
                            }
                        }
                    }
                }
                i87Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(j87Var.x.r.v);
                    for (x87 x87Var4 : DesugarCollections.unmodifiableList(i87Var.v.v)) {
                        if (unmodifiableList.contains(x87Var4) != z3) {
                            d87 d87Var2 = (d87) j87Var.x.P.get(x87Var4.c);
                            if (d87Var2 instanceof i87) {
                                ((i87) d87Var2).w(z3, true);
                            }
                        }
                    }
                }
                l87 l87Var2 = j87Var.x;
                x87 x87Var5 = i87Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(l87Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (x87Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(x87Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((x87) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = l87Var2.m0 && DesugarCollections.unmodifiableList(l87Var2.r.v).size() > 1;
                boolean z5 = l87Var2.m0 && max >= 2;
                if (z4 != z5) {
                    qo9 N = l87Var2.M.N(0);
                    if (N instanceof f87) {
                        f87 f87Var = (f87) N;
                        j87Var.D(z5 ? f87Var.A : 0, f87Var.a);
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
                if (((osa) this.b).a.getImageReceiver().x() != null && !((osa) this.b).a.getImageReceiver().x().m0) {
                    ((osa) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((osa) this.b).a.getImageReceiver().x().D(false);
                    break;
                }
                break;
            case 15:
                f31.u((Activity) this.b, oo6.M0(2131744708, null));
                break;
            case 16:
                vzd vzdVar = ((Toolbar) this.b).i0;
                xe7 xe7Var = vzdVar != null ? vzdVar.b : null;
                if (xe7Var != null) {
                    xe7Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((h2e) this.b).T0(true);
                break;
        }
    }
}
