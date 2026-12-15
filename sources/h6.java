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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        f27 f27Var;
        f27 f27Var2;
        f27 f27Var3;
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
                v91 v91Var = (v91) this.b;
                y91 y91Var = v91Var.y;
                if (v91Var.n != null && y91Var.H) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < v91Var.d) {
                        w91 w91Var = (w91) v91Var.n.get(b, null);
                        if (w91Var != null) {
                            if (i2 == -1) {
                                i2 = w91Var.h;
                            }
                            i3 = w91Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        y91Var.Q = i2;
                        y91Var.R = i3;
                        y91Var.D0();
                        y91Var.u0();
                        break;
                    }
                }
                break;
            case 3:
                e41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                vg2 vg2Var = (vg2) this.b;
                gw1 gw1Var = vg2Var.q1;
                b32 b32Var = new b32(gw1Var.getParentActivity(), gw1Var, false, false, false, gw1Var.getResourceProvider());
                vg2Var.N1 = b32Var;
                b32Var.Y0(ki6.M0(2131752098, null));
                b32 b32Var2 = vg2Var.N1;
                b32Var2.d3 = new og2(vg2Var);
                b32Var2.X0(1, false);
                vg2Var.N1.v0();
                vg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.E0();
                vg2Var.N1.show();
                vg2Var.O1 = new p7a(vg2Var, vg2Var.getContext());
                jo joVar = new jo(vg2Var.getContext(), true, true, true);
                vg2Var.P1 = joVar;
                joVar.setTextSize(bm.M(14.0f));
                vg2Var.P1.setText(ki6.M0(2131745171, null));
                vg2Var.P1.setGravity(17);
                jo joVar2 = vg2Var.P1;
                int i4 = gyb.xi;
                izb.U(joVar2, i4, vg2Var.H0);
                vg2Var.O1.addView(vg2Var.P1, l3f.e(-1, -2, 17));
                p7a p7aVar = vg2Var.O1;
                int M = bm.M(0.0f);
                int i5 = gyb.X5;
                int u0 = gyb.u0(i5, vg2Var.H0);
                int o = hp2.o(gyb.u0(i4, vg2Var.H0), 76);
                izb.R(p7aVar, gyb.g0(M, M, M, M, u0, o, o), izb.M(i5), izb.g(i4, 76), vg2Var.H0);
                vg2Var.O1.setOnClickListener(new gg2(vg2Var, b));
                vg2Var.N1.y2.addView(vg2Var.O1, l3f.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                p44 p44Var = (p44) this.b;
                p54 p54Var = p44Var.G;
                ekd ekdVar = new ekd(p54Var.getContext(), (cyb) null);
                LinearLayout linearLayout = new LinearLayout(p54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                ImageView imageView = new ImageView(p54Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, l3f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(p54Var.getContext());
                jo4.u(15.0f, 2131751123, 1, textView, null);
                izb.X(textView, gyb.h5, p54Var.a2);
                textView.setGravity(ki6.a0 ? 5 : 3);
                textView.setTypeface(bm.o());
                linearLayout.addView(textView, l3f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(p54Var.getContext());
                textView2.setText(bm.V2(ki6.M0(2131751122, null)));
                textView2.setTextSize(1, 15.0f);
                izb.X(textView2, gyb.d5, p54Var.a2);
                textView2.setGravity(ki6.a0 ? 5 : 3);
                linearLayout.addView(textView2, l3f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(p54Var.getContext());
                Object obj = p44Var.x;
                if (obj == null) {
                    obj = p54Var.X0;
                }
                textView3.setText(ki6.a0("EmojiSuggestionsUrl", null, 2131751121, obj));
                textView3.setTextSize(1, 15.0f);
                izb.X(textView3, gyb.e5, p54Var.a2);
                textView3.setGravity(ki6.a0 ? 5 : 3);
                linearLayout.addView(textView3, l3f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new m44(this, zArr, ekdVar));
                ((vy0) ekdVar.a).N = linearLayout;
                ekdVar.O2();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((hq4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                lj5 lj5Var = (lj5) view;
                boolean z = lj5Var.E;
                zz5 zz5Var = (zz5) this.b;
                if (z) {
                    zz5Var.Z1 = null;
                    zz5Var.V1.l(lj5Var.getUid());
                    zz5Var.K1.b(lj5Var);
                    zz5Var.I0(true);
                    bm.Y3(zz5Var.j1);
                    break;
                } else {
                    lj5 lj5Var2 = zz5Var.Z1;
                    if (lj5Var2 != null) {
                        lj5Var2.a();
                    }
                    zz5Var.Z1 = lj5Var;
                    lj5Var.b();
                    break;
                }
            case 8:
                ((cc6) this.b).e.callOnClick();
                break;
            case 9:
                ((s17) this.b).dismiss();
                break;
            case 10:
                v17 v17Var = (v17) this.b;
                d27 d27Var = v17Var.y;
                if (d27Var.N != null) {
                    d27Var.I.removeMessages(2);
                }
                d27Var.N = v17Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) d27Var.O.get(v17Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                v17Var.u(z2);
                v17Var.x.setProgress(i);
                v17Var.v.j(i);
                d27Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                w17 w17Var = (w17) this.b;
                r27 r27Var = w17Var.B.x.f;
                p27 p27Var = w17Var.A;
                r27Var.getClass();
                if (p27Var != null) {
                    r27.b();
                    y55 c = r27.c();
                    if (c.e instanceof g27) {
                        pd3 b2 = c.d.b(p27Var);
                        if (b2 == null || (f27Var = (f27) b2.b) == null || !f27Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((g27) c.e).o(Collections.singletonList(p27Var.b));
                        }
                        w17Var.w.setVisibility(4);
                        w17Var.x.setVisibility(0);
                        break;
                    } else {
                        vrb.b("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    bbd.f("route must not be null");
                    break;
                }
                break;
            case 12:
                a27 a27Var = (a27) this.b;
                boolean v = a27Var.v(a27Var.v);
                boolean z3 = !v;
                boolean e = a27Var.v.e();
                b27 b27Var = a27Var.I;
                if (!v) {
                    r27 r27Var2 = b27Var.x.f;
                    p27 p27Var2 = a27Var.v;
                    r27Var2.getClass();
                    if (p27Var2 == null) {
                        bbd.f("route must not be null");
                        break;
                    } else {
                        r27.b();
                        y55 c2 = r27.c();
                        if (!(c2.e instanceof g27)) {
                            vrb.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            pd3 b3 = c2.d.b(p27Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(p27Var2) || b3 == null || (f27Var3 = (f27) b3.b) == null || !f27Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + p27Var2);
                            } else {
                                ((g27) c2.e).m(p27Var2.b);
                            }
                        }
                    }
                } else {
                    r27 r27Var3 = b27Var.x.f;
                    p27 p27Var3 = a27Var.v;
                    r27Var3.getClass();
                    if (p27Var3 == null) {
                        bbd.f("route must not be null");
                        break;
                    } else {
                        r27.b();
                        y55 c3 = r27.c();
                        if (!(c3.e instanceof g27)) {
                            vrb.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            pd3 b4 = c3.d.b(p27Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(p27Var3) || b4 == null || ((f27Var2 = (f27) b4.b) != null && !f27Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + p27Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((g27) c3.e).n(p27Var3.b);
                            }
                        }
                    }
                }
                a27Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(b27Var.x.r.v);
                    for (p27 p27Var4 : DesugarCollections.unmodifiableList(a27Var.v.v)) {
                        if (unmodifiableList.contains(p27Var4) != z3) {
                            v17 v17Var2 = (v17) b27Var.x.M.get(p27Var4.c);
                            if (v17Var2 instanceof a27) {
                                ((a27) v17Var2).w(z3, true);
                            }
                        }
                    }
                }
                d27 d27Var2 = b27Var.x;
                p27 p27Var5 = a27Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(d27Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (p27Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(p27Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((p27) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = d27Var2.j0 && DesugarCollections.unmodifiableList(d27Var2.r.v).size() > 1;
                boolean z5 = d27Var2.j0 && max >= 2;
                if (z4 != z5) {
                    hh9 M2 = d27Var2.J.M(0);
                    if (M2 instanceof x17) {
                        x17 x17Var = (x17) M2;
                        b27Var.D(z5 ? x17Var.A : 0, x17Var.a);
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
                if (((hka) this.b).a.getImageReceiver().y() != null && !((hka) this.b).a.getImageReceiver().y().l0) {
                    ((hka) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((hka) this.b).a.getImageReceiver().y().D(false);
                    break;
                }
                break;
            case 15:
                v11.u((Activity) this.b, ki6.M0(2131744815, null));
                break;
            case 16:
                r7c r7cVar = ((Toolbar) this.b).f0;
                r87 r87Var = r7cVar != null ? r7cVar.b : null;
                if (r87Var != null) {
                    r87Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((dac) this.b).M0(true);
                break;
        }
    }
}
