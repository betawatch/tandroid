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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        cz6 cz6Var;
        cz6 cz6Var2;
        cz6 cz6Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((f9) this.b).b();
                break;
            case 1:
                sc scVar = (sc) this.b;
                if (view == scVar.i && (message = scVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                scVar.z.obtainMessage(1, scVar.b).sendToTarget();
                break;
            case 2:
                u81 u81Var = (u81) this.b;
                x81 x81Var = u81Var.y;
                if (u81Var.n != null && x81Var.H) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < u81Var.d) {
                        v81 v81Var = (v81) u81Var.n.get(b, null);
                        if (v81Var != null) {
                            if (i2 == -1) {
                                i2 = v81Var.h;
                            }
                            i3 = v81Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        x81Var.Q = i2;
                        x81Var.R = i3;
                        x81Var.B0();
                        x81Var.s0();
                        break;
                    }
                }
                break;
            case 3:
                h31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                rf2 rf2Var = (rf2) this.b;
                ov1 ov1Var = rf2Var.q1;
                j22 j22Var = new j22(ov1Var.getParentActivity(), ov1Var, false, false, false, ov1Var.getResourceProvider());
                rf2Var.N1 = j22Var;
                j22Var.Y0(ve6.M0(2131752096, null));
                j22 j22Var2 = rf2Var.N1;
                j22Var2.d3 = new kf2(rf2Var);
                j22Var2.X0(1, false);
                rf2Var.N1.v0();
                rf2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                rf2Var.N1.show();
                rf2Var.O1 = new rt(rf2Var, rf2Var.getContext());
                hn hnVar = new hn(rf2Var.getContext(), true, true, true);
                rf2Var.P1 = hnVar;
                hnVar.setTextSize(gl.M(14.0f));
                rf2Var.P1.setText(ve6.M0(2131745257, null));
                rf2Var.P1.setGravity(17);
                hn hnVar2 = rf2Var.P1;
                int i4 = ctb.Fi;
                aub.U(hnVar2, i4, rf2Var.H0);
                rf2Var.O1.addView(rf2Var.P1, uxe.e(-1, -2, 17));
                rt rtVar = rf2Var.O1;
                int M = gl.M(0.0f);
                int i5 = ctb.d6;
                int v0 = ctb.v0(i5, rf2Var.H0);
                int o = yn2.o(ctb.v0(i4, rf2Var.H0), 76);
                aub.R(rtVar, ctb.i0(M, M, M, M, v0, o, o), aub.M(i5), aub.g(i4, 76), rf2Var.H0);
                rf2Var.O1.setOnClickListener(new cf2(rf2Var, b));
                rf2Var.N1.y2.addView(rf2Var.O1, uxe.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                x24 x24Var = (x24) this.b;
                x34 x34Var = x24Var.G;
                red redVar = new red(x34Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(x34Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
                ImageView imageView = new ImageView(x34Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, uxe.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(x34Var.getContext());
                of4.v(15.0f, 2131751121, 1, textView, null);
                aub.X(textView, ctb.n5, x34Var.a2);
                textView.setGravity(ve6.a0 ? 5 : 3);
                textView.setTypeface(gl.o());
                linearLayout.addView(textView, uxe.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(x34Var.getContext());
                textView2.setText(gl.T2(ve6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                aub.X(textView2, ctb.j5, x34Var.a2);
                textView2.setGravity(ve6.a0 ? 5 : 3);
                linearLayout.addView(textView2, uxe.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(x34Var.getContext());
                Object obj = x24Var.x;
                if (obj == null) {
                    obj = x34Var.X0;
                }
                textView3.setText(ve6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                aub.X(textView3, ctb.k5, x34Var.a2);
                textView3.setGravity(ve6.a0 ? 5 : 3);
                linearLayout.addView(textView3, uxe.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new u24(this, zArr, redVar));
                ((yx0) redVar.a).N = linearLayout;
                redVar.W0();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((jo4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                ag5 ag5Var = (ag5) view;
                boolean z = ag5Var.E;
                nw5 nw5Var = (nw5) this.b;
                if (z) {
                    nw5Var.Z1 = null;
                    nw5Var.V1.l(ag5Var.getUid());
                    nw5Var.K1.b(ag5Var);
                    nw5Var.I0(true);
                    gl.W3(nw5Var.j1);
                    break;
                } else {
                    ag5 ag5Var2 = nw5Var.Z1;
                    if (ag5Var2 != null) {
                        ag5Var2.a();
                    }
                    nw5Var.Z1 = ag5Var;
                    ag5Var.b();
                    break;
                }
            case 8:
                ((m86) this.b).e.callOnClick();
                break;
            case 9:
                ((py6) this.b).dismiss();
                break;
            case 10:
                sy6 sy6Var = (sy6) this.b;
                az6 az6Var = sy6Var.y;
                if (az6Var.N != null) {
                    az6Var.I.removeMessages(2);
                }
                az6Var.N = sy6Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) az6Var.O.get(sy6Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                sy6Var.u(z2);
                sy6Var.x.setProgress(i);
                sy6Var.v.j(i);
                az6Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                ty6 ty6Var = (ty6) this.b;
                pz6 pz6Var = ty6Var.B.x.f;
                nz6 nz6Var = ty6Var.A;
                pz6Var.getClass();
                if (nz6Var != null) {
                    pz6.b();
                    q25 c = pz6.c();
                    if (c.e instanceof dz6) {
                        tq3 b2 = c.d.b(nz6Var);
                        if (b2 == null || (cz6Var = (cz6) b2.a) == null || !cz6Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((dz6) c.e).o(Collections.singletonList(nz6Var.b));
                        }
                        ty6Var.w.setVisibility(4);
                        ty6Var.x.setVisibility(0);
                        break;
                    } else {
                        qmb.g("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    s5d.j("route must not be null");
                    break;
                }
                break;
            case 12:
                xy6 xy6Var = (xy6) this.b;
                boolean v = xy6Var.v(xy6Var.v);
                boolean z3 = !v;
                boolean e = xy6Var.v.e();
                yy6 yy6Var = xy6Var.I;
                if (!v) {
                    pz6 pz6Var2 = yy6Var.x.f;
                    nz6 nz6Var2 = xy6Var.v;
                    pz6Var2.getClass();
                    if (nz6Var2 == null) {
                        s5d.j("route must not be null");
                        break;
                    } else {
                        pz6.b();
                        q25 c2 = pz6.c();
                        if (!(c2.e instanceof dz6)) {
                            qmb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            tq3 b3 = c2.d.b(nz6Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(nz6Var2) || b3 == null || (cz6Var3 = (cz6) b3.a) == null || !cz6Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + nz6Var2);
                            } else {
                                ((dz6) c2.e).m(nz6Var2.b);
                            }
                        }
                    }
                } else {
                    pz6 pz6Var3 = yy6Var.x.f;
                    nz6 nz6Var3 = xy6Var.v;
                    pz6Var3.getClass();
                    if (nz6Var3 == null) {
                        s5d.j("route must not be null");
                        break;
                    } else {
                        pz6.b();
                        q25 c3 = pz6.c();
                        if (!(c3.e instanceof dz6)) {
                            qmb.g("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            tq3 b4 = c3.d.b(nz6Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(nz6Var3) || b4 == null || ((cz6Var2 = (cz6) b4.a) != null && !cz6Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + nz6Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((dz6) c3.e).n(nz6Var3.b);
                            }
                        }
                    }
                }
                xy6Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(yy6Var.x.r.v);
                    for (nz6 nz6Var4 : DesugarCollections.unmodifiableList(xy6Var.v.v)) {
                        if (unmodifiableList.contains(nz6Var4) != z3) {
                            sy6 sy6Var2 = (sy6) yy6Var.x.M.get(nz6Var4.c);
                            if (sy6Var2 instanceof xy6) {
                                ((xy6) sy6Var2).w(z3, true);
                            }
                        }
                    }
                }
                az6 az6Var2 = yy6Var.x;
                nz6 nz6Var5 = xy6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(az6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (nz6Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(nz6Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((nz6) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = az6Var2.j0 && DesugarCollections.unmodifiableList(az6Var2.r.v).size() > 1;
                boolean z5 = az6Var2.j0 && max >= 2;
                if (z4 != z5) {
                    yc9 L = az6Var2.J.L(0);
                    if (L instanceof uy6) {
                        uy6 uy6Var = (uy6) L;
                        yy6Var.D(z5 ? uy6Var.A : 0, uy6Var.a);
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
                if (((vfa) this.b).a.getImageReceiver().y() != null && !((vfa) this.b).a.getImageReceiver().y().l0) {
                    ((vfa) this.b).a.getImageReceiver().y().I(0, false, false);
                    ((vfa) this.b).a.getImageReceiver().y().C(false);
                    break;
                }
                break;
            case 15:
                y01.u((Activity) this.b, ve6.M0(2131744904, null));
                break;
            case 16:
                j2c j2cVar = ((Toolbar) this.b).f0;
                o57 o57Var = j2cVar != null ? j2cVar.b : null;
                if (o57Var != null) {
                    o57Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((w4c) this.b).K0(true);
                break;
        }
    }
}
