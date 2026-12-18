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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
        x77 x77Var;
        x77 x77Var2;
        x77 x77Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((i9) this.b).b();
                break;
            case 1:
                ed edVar = (ed) this.b;
                if (view == edVar.i && (message = edVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                edVar.z.obtainMessage(1, edVar.b).sendToTarget();
                break;
            case 2:
                ma1 ma1Var = (ma1) this.b;
                pa1 pa1Var = ma1Var.y;
                if (ma1Var.n != null && pa1Var.K) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < ma1Var.d) {
                        na1 na1Var = (na1) ma1Var.n.get(b, null);
                        if (na1Var != null) {
                            if (i2 == -1) {
                                i2 = na1Var.h;
                            }
                            i3 = na1Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        pa1Var.T = i2;
                        pa1Var.U = i3;
                        pa1Var.K0();
                        pa1Var.B0();
                        break;
                    }
                }
                break;
            case 3:
                w41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                yh2 yh2Var = (yh2) this.b;
                zw1 zw1Var = yh2Var.t1;
                d42 d42Var = new d42(zw1Var.getParentActivity(), zw1Var, false, false, false, zw1Var.getResourceProvider());
                yh2Var.Q1 = d42Var;
                d42Var.Y0(on6.M0(2131752098, null));
                d42 d42Var2 = yh2Var.Q1;
                d42Var2.g3 = new rh2(yh2Var);
                d42Var2.X0(1, false);
                yh2Var.Q1.u0();
                yh2Var.Q1.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                yh2Var.Q1.show();
                yh2Var.R1 = new gfa(yh2Var, yh2Var.getContext());
                ko koVar = new ko(yh2Var.getContext(), true, true, true);
                yh2Var.S1 = koVar;
                koVar.setTextSize(cm.M(14.0f));
                yh2Var.S1.setText(on6.M0(2131745135, null));
                yh2Var.S1.setGravity(17);
                ko koVar2 = yh2Var.S1;
                int i4 = j6c.xi;
                m7c.U(koVar2, i4, yh2Var.K0);
                yh2Var.R1.addView(yh2Var.S1, zdf.e(-1, -2, 17));
                gfa gfaVar = yh2Var.R1;
                int M = cm.M(0.0f);
                int i5 = j6c.X5;
                int u0 = j6c.u0(i5, yh2Var.K0);
                int o = lq2.o(j6c.u0(i4, yh2Var.K0), 76);
                m7c.R(gfaVar, j6c.g0(M, M, M, M, u0, o, o), m7c.M(i5), m7c.g(i4, 76), yh2Var.K0);
                yh2Var.R1.setOnClickListener(new jh2(yh2Var, b));
                yh2Var.Q1.B2.addView(yh2Var.R1, zdf.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                i74 i74Var = (i74) this.b;
                i84 i84Var = i74Var.J;
                sud sudVar = new sud(i84Var.getContext(), (f6c) null);
                LinearLayout linearLayout = new LinearLayout(i84Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(cm.M(21.0f), 0, cm.M(21.0f), 0);
                ImageView imageView = new ImageView(i84Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, zdf.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(i84Var.getContext());
                nk4.u(15.0f, 2131751123, 1, textView, null);
                m7c.X(textView, j6c.h5, i84Var.d2);
                textView.setGravity(on6.a0 ? 5 : 3);
                textView.setTypeface(cm.o());
                linearLayout.addView(textView, zdf.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(i84Var.getContext());
                textView2.setText(cm.V2(on6.M0(2131751122, null)));
                textView2.setTextSize(1, 15.0f);
                m7c.X(textView2, j6c.d5, i84Var.d2);
                textView2.setGravity(on6.a0 ? 5 : 3);
                linearLayout.addView(textView2, zdf.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(i84Var.getContext());
                Object obj = i74Var.x;
                if (obj == null) {
                    obj = i84Var.a1;
                }
                textView3.setText(on6.a0("EmojiSuggestionsUrl", null, 2131751121, obj));
                textView3.setTextSize(1, 15.0f);
                m7c.X(textView3, j6c.e5, i84Var.d2);
                textView3.setGravity(on6.a0 ? 5 : 3);
                linearLayout.addView(textView3, zdf.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new f74(this, zArr, sudVar));
                ((jz0) sudVar.b).Q = linearLayout;
                sudVar.m1();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((au4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                eo5 eo5Var = (eo5) view;
                boolean z = eo5Var.H;
                c56 c56Var = (c56) this.b;
                if (z) {
                    c56Var.c2 = null;
                    c56Var.Y1.l(eo5Var.getUid());
                    c56Var.N1.b(eo5Var);
                    c56Var.I0(true);
                    cm.Y3(c56Var.m1);
                    break;
                } else {
                    eo5 eo5Var2 = c56Var.c2;
                    if (eo5Var2 != null) {
                        eo5Var2.a();
                    }
                    c56Var.c2 = eo5Var;
                    eo5Var.b();
                    break;
                }
            case 8:
                ((gh6) this.b).e.callOnClick();
                break;
            case 9:
                ((k77) this.b).dismiss();
                break;
            case 10:
                n77 n77Var = (n77) this.b;
                v77 v77Var = n77Var.y;
                if (v77Var.Q != null) {
                    v77Var.L.removeMessages(2);
                }
                v77Var.Q = n77Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) v77Var.R.get(n77Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                n77Var.u(z2);
                n77Var.x.setProgress(i);
                n77Var.v.j(i);
                v77Var.L.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                o77 o77Var = (o77) this.b;
                j87 j87Var = o77Var.B.x.f;
                h87 h87Var = o77Var.A;
                j87Var.getClass();
                if (h87Var != null) {
                    j87.b();
                    la5 c = j87.c();
                    if (c.e instanceof y77) {
                        ah3 b2 = c.d.b(h87Var);
                        if (b2 == null || (x77Var = (x77) b2.a) == null || !x77Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((y77) c.e).o(Collections.singletonList(h87Var.b));
                        }
                        o77Var.w.setVisibility(4);
                        o77Var.x.setVisibility(0);
                        break;
                    } else {
                        wzb.b("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    ild.c("route must not be null");
                    break;
                }
                break;
            case 12:
                s77 s77Var = (s77) this.b;
                boolean v = s77Var.v(s77Var.v);
                boolean z3 = !v;
                boolean e = s77Var.v.e();
                t77 t77Var = s77Var.I;
                if (!v) {
                    j87 j87Var2 = t77Var.x.f;
                    h87 h87Var2 = s77Var.v;
                    j87Var2.getClass();
                    if (h87Var2 == null) {
                        ild.c("route must not be null");
                        break;
                    } else {
                        j87.b();
                        la5 c2 = j87.c();
                        if (!(c2.e instanceof y77)) {
                            wzb.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            ah3 b3 = c2.d.b(h87Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(h87Var2) || b3 == null || (x77Var3 = (x77) b3.a) == null || !x77Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + h87Var2);
                            } else {
                                ((y77) c2.e).m(h87Var2.b);
                            }
                        }
                    }
                } else {
                    j87 j87Var3 = t77Var.x.f;
                    h87 h87Var3 = s77Var.v;
                    j87Var3.getClass();
                    if (h87Var3 == null) {
                        ild.c("route must not be null");
                        break;
                    } else {
                        j87.b();
                        la5 c3 = j87.c();
                        if (!(c3.e instanceof y77)) {
                            wzb.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            ah3 b4 = c3.d.b(h87Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(h87Var3) || b4 == null || ((x77Var2 = (x77) b4.a) != null && !x77Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + h87Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((y77) c3.e).n(h87Var3.b);
                            }
                        }
                    }
                }
                s77Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(t77Var.x.r.v);
                    for (h87 h87Var4 : DesugarCollections.unmodifiableList(s77Var.v.v)) {
                        if (unmodifiableList.contains(h87Var4) != z3) {
                            n77 n77Var2 = (n77) t77Var.x.P.get(h87Var4.c);
                            if (n77Var2 instanceof s77) {
                                ((s77) n77Var2).w(z3, true);
                            }
                        }
                    }
                }
                v77 v77Var2 = t77Var.x;
                h87 h87Var5 = s77Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(v77Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (h87Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(h87Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((h87) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = v77Var2.m0 && DesugarCollections.unmodifiableList(v77Var2.r.v).size() > 1;
                boolean z5 = v77Var2.m0 && max >= 2;
                if (z4 != z5) {
                    co9 N = v77Var2.M.N(0);
                    if (N instanceof p77) {
                        p77 p77Var = (p77) N;
                        t77Var.D(z5 ? p77Var.A : 0, p77Var.a);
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
                if (((dsa) this.b).a.getImageReceiver().x() != null && !((dsa) this.b).a.getImageReceiver().x().m0) {
                    ((dsa) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((dsa) this.b).a.getImageReceiver().x().D(false);
                    break;
                }
                break;
            case 15:
                l21.u((Activity) this.b, on6.M0(2131744779, null));
                break;
            case 16:
                yfc yfcVar = ((Toolbar) this.b).i0;
                he7 he7Var = yfcVar != null ? yfcVar.b : null;
                if (he7Var != null) {
                    he7Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((lic) this.b).T0(true);
                break;
        }
    }
}
