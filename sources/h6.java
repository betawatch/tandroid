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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        i37 i37Var;
        i37 i37Var2;
        i37 i37Var3;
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
                s91 s91Var = (s91) this.b;
                v91 v91Var = s91Var.y;
                if (s91Var.n != null && v91Var.H) {
                    int i2 = -1;
                    int i3 = -1;
                    while (b < s91Var.d) {
                        t91 t91Var = (t91) s91Var.n.get(b, null);
                        if (t91Var != null) {
                            if (i2 == -1) {
                                i2 = t91Var.h;
                            }
                            i3 = t91Var.h;
                        }
                        b++;
                    }
                    if (i2 >= 0 && i3 >= 0) {
                        v91Var.Q = i2;
                        v91Var.R = i3;
                        v91Var.D0();
                        v91Var.u0();
                        break;
                    }
                }
                break;
            case 3:
                b41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                vg2 vg2Var = (vg2) this.b;
                zv1 zv1Var = vg2Var.q1;
                u22 u22Var = new u22(zv1Var.getParentActivity(), zv1Var, false, false, false, zv1Var.getResourceProvider());
                vg2Var.N1 = u22Var;
                u22Var.Y0(wi6.M0(2131752095, null));
                u22 u22Var2 = vg2Var.N1;
                u22Var2.d3 = new og2(vg2Var);
                u22Var2.X0(1, false);
                vg2Var.N1.v0();
                vg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                vg2Var.N1.show();
                vg2Var.O1 = new k9a(vg2Var, vg2Var.getContext());
                jo joVar = new jo(vg2Var.getContext(), true, true, true);
                vg2Var.P1 = joVar;
                joVar.setTextSize(bm.M(14.0f));
                vg2Var.P1.setText(wi6.M0(2131745121, null));
                vg2Var.P1.setGravity(17);
                jo joVar2 = vg2Var.P1;
                int i4 = p0c.xi;
                r1c.U(joVar2, i4, vg2Var.H0);
                vg2Var.O1.addView(vg2Var.P1, o6f.e(-1, -2, 17));
                k9a k9aVar = vg2Var.O1;
                int M = bm.M(0.0f);
                int i5 = p0c.X5;
                int u0 = p0c.u0(i5, vg2Var.H0);
                int p = fp2.p(p0c.u0(i4, vg2Var.H0), 76);
                r1c.R(k9aVar, p0c.h0(M, M, M, M, u0, p, p), r1c.M(i5), r1c.g(i4, 76), vg2Var.H0);
                vg2Var.O1.setOnClickListener(new gg2(vg2Var, b));
                vg2Var.N1.y2.addView(vg2Var.O1, o6f.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                n44 n44Var = (n44) this.b;
                n54 n54Var = n44Var.G;
                mnd mndVar = new mnd(n54Var.getContext(), (k0c) null);
                LinearLayout linearLayout = new LinearLayout(n54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                ImageView imageView = new ImageView(n54Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, o6f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(n54Var.getContext());
                ho4.u(15.0f, 2131751120, 1, textView, null);
                r1c.X(textView, p0c.h5, n54Var.a2);
                textView.setGravity(wi6.a0 ? 5 : 3);
                textView.setTypeface(bm.o());
                linearLayout.addView(textView, o6f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(n54Var.getContext());
                textView2.setText(bm.W2(wi6.M0(2131751119, null)));
                textView2.setTextSize(1, 15.0f);
                r1c.X(textView2, p0c.d5, n54Var.a2);
                textView2.setGravity(wi6.a0 ? 5 : 3);
                linearLayout.addView(textView2, o6f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(n54Var.getContext());
                Object obj = n44Var.x;
                if (obj == null) {
                    obj = n54Var.X0;
                }
                textView3.setText(wi6.a0("EmojiSuggestionsUrl", null, 2131751118, obj));
                textView3.setTextSize(1, 15.0f);
                r1c.X(textView3, p0c.e5, n54Var.a2);
                textView3.setGravity(wi6.a0 ? 5 : 3);
                linearLayout.addView(textView3, o6f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new k44(this, zArr, mndVar));
                ((ry0) mndVar.b).N = linearLayout;
                mndVar.i1();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((gq4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                wj5 wj5Var = (wj5) view;
                boolean z = wj5Var.E;
                k06 k06Var = (k06) this.b;
                if (z) {
                    k06Var.Z1 = null;
                    k06Var.V1.l(wj5Var.getUid());
                    k06Var.K1.b(wj5Var);
                    k06Var.J0(true);
                    bm.Z3(k06Var.j1);
                    break;
                } else {
                    wj5 wj5Var2 = k06Var.Z1;
                    if (wj5Var2 != null) {
                        wj5Var2.a();
                    }
                    k06Var.Z1 = wj5Var;
                    wj5Var.b();
                    break;
                }
            case 8:
                ((oc6) this.b).e.callOnClick();
                break;
            case 9:
                ((v27) this.b).dismiss();
                break;
            case 10:
                y27 y27Var = (y27) this.b;
                g37 g37Var = y27Var.y;
                if (g37Var.N != null) {
                    g37Var.I.removeMessages(2);
                }
                g37Var.N = y27Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) g37Var.O.get(y27Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                y27Var.u(z2);
                y27Var.x.setProgress(i);
                y27Var.v.j(i);
                g37Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                z27 z27Var = (z27) this.b;
                u37 u37Var = z27Var.B.x.f;
                s37 s37Var = z27Var.A;
                u37Var.getClass();
                if (s37Var != null) {
                    u37.b();
                    h65 c = u37.c();
                    if (c.e instanceof j37) {
                        en4 b2 = c.d.b(s37Var);
                        if (b2 == null || (i37Var = (i37) b2.b) == null || !i37Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((j37) c.e).o(Collections.singletonList(s37Var.b));
                        }
                        z27Var.w.setVisibility(4);
                        z27Var.x.setVisibility(0);
                        break;
                    } else {
                        cub.b("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    hed.e("route must not be null");
                    break;
                }
                break;
            case 12:
                d37 d37Var = (d37) this.b;
                boolean v = d37Var.v(d37Var.v);
                boolean z3 = !v;
                boolean e = d37Var.v.e();
                e37 e37Var = d37Var.I;
                if (!v) {
                    u37 u37Var2 = e37Var.x.f;
                    s37 s37Var2 = d37Var.v;
                    u37Var2.getClass();
                    if (s37Var2 == null) {
                        hed.e("route must not be null");
                        break;
                    } else {
                        u37.b();
                        h65 c2 = u37.c();
                        if (!(c2.e instanceof j37)) {
                            cub.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            en4 b3 = c2.d.b(s37Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(s37Var2) || b3 == null || (i37Var3 = (i37) b3.b) == null || !i37Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + s37Var2);
                            } else {
                                ((j37) c2.e).m(s37Var2.b);
                            }
                        }
                    }
                } else {
                    u37 u37Var3 = e37Var.x.f;
                    s37 s37Var3 = d37Var.v;
                    u37Var3.getClass();
                    if (s37Var3 == null) {
                        hed.e("route must not be null");
                        break;
                    } else {
                        u37.b();
                        h65 c3 = u37.c();
                        if (!(c3.e instanceof j37)) {
                            cub.b("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            en4 b4 = c3.d.b(s37Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(s37Var3) || b4 == null || ((i37Var2 = (i37) b4.b) != null && !i37Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + s37Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((j37) c3.e).n(s37Var3.b);
                            }
                        }
                    }
                }
                d37Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(e37Var.x.r.v);
                    for (s37 s37Var4 : DesugarCollections.unmodifiableList(d37Var.v.v)) {
                        if (unmodifiableList.contains(s37Var4) != z3) {
                            y27 y27Var2 = (y27) e37Var.x.M.get(s37Var4.c);
                            if (y27Var2 instanceof d37) {
                                ((d37) y27Var2).w(z3, true);
                            }
                        }
                    }
                }
                g37 g37Var2 = e37Var.x;
                s37 s37Var5 = d37Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(g37Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (s37Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(s37Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((s37) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = g37Var2.j0 && DesugarCollections.unmodifiableList(g37Var2.r.v).size() > 1;
                boolean z5 = g37Var2.j0 && max >= 2;
                if (z4 != z5) {
                    cj9 N = g37Var2.J.N(0);
                    if (N instanceof a37) {
                        a37 a37Var = (a37) N;
                        e37Var.D(z5 ? a37Var.A : 0, a37Var.a);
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
                if (((ema) this.b).a.getImageReceiver().x() != null && !((ema) this.b).a.getImageReceiver().x().j0) {
                    ((ema) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((ema) this.b).a.getImageReceiver().x().D(false);
                    break;
                }
                break;
            case 15:
                s11.u((Activity) this.b, wi6.M0(2131744736, null));
                break;
            case 16:
                gac gacVar = ((Toolbar) this.b).f0;
                t97 t97Var = gacVar != null ? gacVar.b : null;
                if (t97Var != null) {
                    t97Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((scc) this.b).M0(true);
                break;
        }
    }
}
