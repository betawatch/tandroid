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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        d27 d27Var;
        d27 d27Var2;
        d27 d27Var3;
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
                b32Var.Y0(ii6.M0(2131752098, null));
                b32 b32Var2 = vg2Var.N1;
                b32Var2.d3 = new og2(vg2Var);
                b32Var2.X0(1, false);
                vg2Var.N1.v0();
                vg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.E0();
                vg2Var.N1.show();
                vg2Var.O1 = new n7a(vg2Var, vg2Var.getContext());
                jo joVar = new jo(vg2Var.getContext(), true, true, true);
                vg2Var.P1 = joVar;
                joVar.setTextSize(bm.M(14.0f));
                vg2Var.P1.setText(ii6.M0(2131745171, null));
                vg2Var.P1.setGravity(17);
                jo joVar2 = vg2Var.P1;
                int i4 = eyb.xi;
                gzb.U(joVar2, i4, vg2Var.H0);
                vg2Var.O1.addView(vg2Var.P1, j3f.e(-1, -2, 17));
                n7a n7aVar = vg2Var.O1;
                int M = bm.M(0.0f);
                int i5 = eyb.X5;
                int u0 = eyb.u0(i5, vg2Var.H0);
                int o = hp2.o(eyb.u0(i4, vg2Var.H0), 76);
                gzb.R(n7aVar, eyb.g0(M, M, M, M, u0, o, o), gzb.M(i5), gzb.g(i4, 76), vg2Var.H0);
                vg2Var.O1.setOnClickListener(new gg2(vg2Var, b));
                vg2Var.N1.y2.addView(vg2Var.O1, j3f.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                p44 p44Var = (p44) this.b;
                p54 p54Var = p44Var.G;
                ckd ckdVar = new ckd(p54Var.getContext(), (ayb) null);
                LinearLayout linearLayout = new LinearLayout(p54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                ImageView imageView = new ImageView(p54Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, j3f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(p54Var.getContext());
                jo4.u(15.0f, 2131751123, 1, textView, null);
                gzb.X(textView, eyb.h5, p54Var.a2);
                textView.setGravity(ii6.a0 ? 5 : 3);
                textView.setTypeface(bm.o());
                linearLayout.addView(textView, j3f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(p54Var.getContext());
                textView2.setText(bm.V2(ii6.M0(2131751122, null)));
                textView2.setTextSize(1, 15.0f);
                gzb.X(textView2, eyb.d5, p54Var.a2);
                textView2.setGravity(ii6.a0 ? 5 : 3);
                linearLayout.addView(textView2, j3f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(p54Var.getContext());
                Object obj = p44Var.x;
                if (obj == null) {
                    obj = p54Var.X0;
                }
                textView3.setText(ii6.a0("EmojiSuggestionsUrl", null, 2131751121, obj));
                textView3.setTextSize(1, 15.0f);
                gzb.X(textView3, eyb.e5, p54Var.a2);
                textView3.setGravity(ii6.a0 ? 5 : 3);
                linearLayout.addView(textView3, j3f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new m44(this, zArr, ckdVar));
                ((vy0) ckdVar.a).N = linearLayout;
                ckdVar.O2();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((hq4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                jj5 jj5Var = (jj5) view;
                boolean z = jj5Var.E;
                xz5 xz5Var = (xz5) this.b;
                if (z) {
                    xz5Var.Z1 = null;
                    xz5Var.V1.l(jj5Var.getUid());
                    xz5Var.K1.b(jj5Var);
                    xz5Var.I0(true);
                    bm.Y3(xz5Var.j1);
                    break;
                } else {
                    jj5 jj5Var2 = xz5Var.Z1;
                    if (jj5Var2 != null) {
                        jj5Var2.a();
                    }
                    xz5Var.Z1 = jj5Var;
                    jj5Var.b();
                    break;
                }
            case 8:
                ((ac6) this.b).e.callOnClick();
                break;
            case 9:
                ((q17) this.b).dismiss();
                break;
            case 10:
                t17 t17Var = (t17) this.b;
                b27 b27Var = t17Var.y;
                if (b27Var.N != null) {
                    b27Var.I.removeMessages(2);
                }
                b27Var.N = t17Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) b27Var.O.get(t17Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                t17Var.u(z2);
                t17Var.x.setProgress(i);
                t17Var.v.j(i);
                b27Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                u17 u17Var = (u17) this.b;
                p27 p27Var = u17Var.B.x.f;
                n27 n27Var = u17Var.A;
                p27Var.getClass();
                if (n27Var != null) {
                    p27.b();
                    w55 c = p27.c();
                    if (c.e instanceof e27) {
                        pd3 b2 = c.d.b(n27Var);
                        if (b2 == null || (d27Var = (d27) b2.b) == null || !d27Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((e27) c.e).o(Collections.singletonList(n27Var.b));
                        }
                        u17Var.w.setVisibility(4);
                        u17Var.x.setVisibility(0);
                        break;
                    } else {
                        trb.b("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    zad.f("route must not be null");
                    break;
                }
                break;
            case 12:
                y17 y17Var = (y17) this.b;
                boolean v = y17Var.v(y17Var.v);
                boolean z3 = !v;
                boolean e = y17Var.v.e();
                z17 z17Var = y17Var.I;
                if (!v) {
                    p27 p27Var2 = z17Var.x.f;
                    n27 n27Var2 = y17Var.v;
                    p27Var2.getClass();
                    if (n27Var2 == null) {
                        zad.f("route must not be null");
                        break;
                    } else {
                        p27.b();
                        w55 c2 = p27.c();
                        if (!(c2.e instanceof e27)) {
                            trb.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            pd3 b3 = c2.d.b(n27Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(n27Var2) || b3 == null || (d27Var3 = (d27) b3.b) == null || !d27Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + n27Var2);
                            } else {
                                ((e27) c2.e).m(n27Var2.b);
                            }
                        }
                    }
                } else {
                    p27 p27Var3 = z17Var.x.f;
                    n27 n27Var3 = y17Var.v;
                    p27Var3.getClass();
                    if (n27Var3 == null) {
                        zad.f("route must not be null");
                        break;
                    } else {
                        p27.b();
                        w55 c3 = p27.c();
                        if (!(c3.e instanceof e27)) {
                            trb.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            pd3 b4 = c3.d.b(n27Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(n27Var3) || b4 == null || ((d27Var2 = (d27) b4.b) != null && !d27Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + n27Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((e27) c3.e).n(n27Var3.b);
                            }
                        }
                    }
                }
                y17Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(z17Var.x.r.v);
                    for (n27 n27Var4 : DesugarCollections.unmodifiableList(y17Var.v.v)) {
                        if (unmodifiableList.contains(n27Var4) != z3) {
                            t17 t17Var2 = (t17) z17Var.x.M.get(n27Var4.c);
                            if (t17Var2 instanceof y17) {
                                ((y17) t17Var2).w(z3, true);
                            }
                        }
                    }
                }
                b27 b27Var2 = z17Var.x;
                n27 n27Var5 = y17Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(b27Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (n27Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(n27Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((n27) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = b27Var2.j0 && DesugarCollections.unmodifiableList(b27Var2.r.v).size() > 1;
                boolean z5 = b27Var2.j0 && max >= 2;
                if (z4 != z5) {
                    fh9 M2 = b27Var2.J.M(0);
                    if (M2 instanceof v17) {
                        v17 v17Var = (v17) M2;
                        z17Var.D(z5 ? v17Var.A : 0, v17Var.a);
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
                if (((fka) this.b).a.getImageReceiver().y() != null && !((fka) this.b).a.getImageReceiver().y().l0) {
                    ((fka) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((fka) this.b).a.getImageReceiver().y().D(false);
                    break;
                }
                break;
            case 15:
                v11.u((Activity) this.b, ii6.M0(2131744815, null));
                break;
            case 16:
                p7c p7cVar = ((Toolbar) this.b).f0;
                p87 p87Var = p7cVar != null ? p7cVar.b : null;
                if (p87Var != null) {
                    p87Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((bac) this.b).M0(true);
                break;
        }
    }
}
