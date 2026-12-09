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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        r17 r17Var;
        r17 r17Var2;
        r17 r17Var3;
        Message message2 = null;
        message2 = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((h9) this.b).b();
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
                        v91Var.C0();
                        v91Var.t0();
                        break;
                    }
                }
                break;
            case 3:
                e41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                break;
            case 4:
                ng2 ng2Var = (ng2) this.b;
                kw1 kw1Var = ng2Var.q1;
                f32 f32Var = new f32(kw1Var.getParentActivity(), kw1Var, false, false, false, kw1Var.getResourceProvider());
                ng2Var.N1 = f32Var;
                f32Var.Y0(kh6.M0(2131752097, null));
                f32 f32Var2 = ng2Var.N1;
                f32Var2.d3 = new gg2(ng2Var);
                f32Var2.X0(1, false);
                ng2Var.N1.v0();
                ng2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                ng2Var.N1.show();
                ng2Var.O1 = new pu(ng2Var, ng2Var.getContext());
                io ioVar = new io(ng2Var.getContext(), true, true, true);
                ng2Var.P1 = ioVar;
                ioVar.setTextSize(bm.M(14.0f));
                ng2Var.P1.setText(kh6.M0(2131745201, null));
                ng2Var.P1.setGravity(17);
                io ioVar2 = ng2Var.P1;
                int i4 = nwb.Di;
                lxb.U(ioVar2, i4, ng2Var.H0);
                ng2Var.O1.addView(ng2Var.P1, k1f.e(-1, -2, 17));
                pu puVar = ng2Var.O1;
                int M = bm.M(0.0f);
                int i5 = nwb.d6;
                int w0 = nwb.w0(i5, ng2Var.H0);
                int o = vo2.o(nwb.w0(i4, ng2Var.H0), 76);
                lxb.R(puVar, nwb.i0(M, M, M, M, w0, o, o), lxb.M(i5), lxb.g(i4, 76), ng2Var.H0);
                ng2Var.O1.setOnClickListener(new yf2(ng2Var, b));
                ng2Var.N1.y2.addView(ng2Var.O1, k1f.e(-1, -2, 80));
                break;
            case 5:
                boolean[] zArr = new boolean[1];
                a44 a44Var = (a44) this.b;
                a54 a54Var = a44Var.G;
                oo6 oo6Var = new oo6(a54Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(a54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                ImageView imageView = new ImageView(a54Var.getContext());
                imageView.setImageResource(R.drawable.smiles_info);
                linearLayout.addView(imageView, k1f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(a54Var.getContext());
                bh4.u(15.0f, 2131751122, 1, textView, null);
                lxb.X(textView, nwb.n5, a54Var.a2);
                textView.setGravity(kh6.a0 ? 5 : 3);
                textView.setTypeface(bm.o());
                linearLayout.addView(textView, k1f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(a54Var.getContext());
                textView2.setText(bm.V2(kh6.M0(2131751121, null)));
                textView2.setTextSize(1, 15.0f);
                lxb.X(textView2, nwb.j5, a54Var.a2);
                textView2.setGravity(kh6.a0 ? 5 : 3);
                linearLayout.addView(textView2, k1f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(a54Var.getContext());
                Object obj = a44Var.x;
                if (obj == null) {
                    obj = a54Var.X0;
                }
                textView3.setText(kh6.a0("EmojiSuggestionsUrl", null, 2131751120, obj));
                textView3.setTextSize(1, 15.0f);
                lxb.X(textView3, nwb.k5, a54Var.a2);
                textView3.setGravity(kh6.a0 ? 5 : 3);
                linearLayout.addView(textView3, k1f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new x34(this, zArr, oo6Var));
                ((vy0) oo6Var.a).N = linearLayout;
                oo6Var.P0();
                break;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((tp4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    break;
                }
                break;
            case 7:
                mi5 mi5Var = (mi5) view;
                boolean z = mi5Var.E;
                az5 az5Var = (az5) this.b;
                if (z) {
                    az5Var.Z1 = null;
                    az5Var.V1.l(mi5Var.getUid());
                    az5Var.K1.b(mi5Var);
                    az5Var.I0(true);
                    bm.Y3(az5Var.j1);
                    break;
                } else {
                    mi5 mi5Var2 = az5Var.Z1;
                    if (mi5Var2 != null) {
                        mi5Var2.a();
                    }
                    az5Var.Z1 = mi5Var;
                    mi5Var.b();
                    break;
                }
            case 8:
                ((cb6) this.b).e.callOnClick();
                break;
            case 9:
                ((e17) this.b).dismiss();
                break;
            case 10:
                h17 h17Var = (h17) this.b;
                p17 p17Var = h17Var.y;
                if (p17Var.N != null) {
                    p17Var.I.removeMessages(2);
                }
                p17Var.N = h17Var.v;
                boolean isActivated = view.isActivated();
                boolean z2 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) p17Var.O.get(h17Var.v.c);
                    i = num == null ? 1 : Math.max(1, num.intValue());
                }
                h17Var.u(z2);
                h17Var.x.setProgress(i);
                h17Var.v.j(i);
                p17Var.I.sendEmptyMessageDelayed(2, 500L);
                break;
            case 11:
                i17 i17Var = (i17) this.b;
                d27 d27Var = i17Var.B.x.f;
                b27 b27Var = i17Var.A;
                d27Var.getClass();
                if (b27Var != null) {
                    d27.b();
                    e55 c = d27.c();
                    if (c.e instanceof s17) {
                        tm4 b2 = c.d.b(b27Var);
                        if (b2 == null || (r17Var = (r17) b2.b) == null || !r17Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((s17) c.e).o(Collections.singletonList(b27Var.b));
                        }
                        i17Var.w.setVisibility(4);
                        i17Var.x.setVisibility(0);
                        break;
                    } else {
                        bqb.d("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    c9d.i("route must not be null");
                    break;
                }
                break;
            case 12:
                m17 m17Var = (m17) this.b;
                boolean v = m17Var.v(m17Var.v);
                boolean z3 = !v;
                boolean e = m17Var.v.e();
                n17 n17Var = m17Var.I;
                if (!v) {
                    d27 d27Var2 = n17Var.x.f;
                    b27 b27Var2 = m17Var.v;
                    d27Var2.getClass();
                    if (b27Var2 == null) {
                        c9d.i("route must not be null");
                        break;
                    } else {
                        d27.b();
                        e55 c2 = d27.c();
                        if (!(c2.e instanceof s17)) {
                            bqb.d("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            tm4 b3 = c2.d.b(b27Var2);
                            if (DesugarCollections.unmodifiableList(c2.d.v).contains(b27Var2) || b3 == null || (r17Var3 = (r17) b3.b) == null || !r17Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + b27Var2);
                            } else {
                                ((s17) c2.e).m(b27Var2.b);
                            }
                        }
                    }
                } else {
                    d27 d27Var3 = n17Var.x.f;
                    b27 b27Var3 = m17Var.v;
                    d27Var3.getClass();
                    if (b27Var3 == null) {
                        c9d.i("route must not be null");
                        break;
                    } else {
                        d27.b();
                        e55 c3 = d27.c();
                        if (!(c3.e instanceof s17)) {
                            bqb.d("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            tm4 b4 = c3.d.b(b27Var3);
                            if (!DesugarCollections.unmodifiableList(c3.d.v).contains(b27Var3) || b4 == null || ((r17Var2 = (r17) b4.b) != null && !r17Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + b27Var3);
                            } else if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((s17) c3.e).n(b27Var3.b);
                            }
                        }
                    }
                }
                m17Var.w(z3, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(n17Var.x.r.v);
                    for (b27 b27Var4 : DesugarCollections.unmodifiableList(m17Var.v.v)) {
                        if (unmodifiableList.contains(b27Var4) != z3) {
                            h17 h17Var2 = (h17) n17Var.x.M.get(b27Var4.c);
                            if (h17Var2 instanceof m17) {
                                ((m17) h17Var2).w(z3, true);
                            }
                        }
                    }
                }
                p17 p17Var2 = n17Var.x;
                b27 b27Var5 = m17Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(p17Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (b27Var5.e()) {
                    Iterator it = DesugarCollections.unmodifiableList(b27Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((b27) it.next()) != z3) {
                            max += !v ? 1 : -1;
                        }
                    }
                } else {
                    max += v ? -1 : 1;
                }
                boolean z4 = p17Var2.j0 && DesugarCollections.unmodifiableList(p17Var2.r.v).size() > 1;
                boolean z5 = p17Var2.j0 && max >= 2;
                if (z4 != z5) {
                    ig9 L = p17Var2.J.L(0);
                    if (L instanceof j17) {
                        j17 j17Var = (j17) L;
                        n17Var.D(z5 ? j17Var.A : 0, j17Var.a);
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
                if (((yia) this.b).a.getImageReceiver().y() != null && !((yia) this.b).a.getImageReceiver().y().l0) {
                    ((yia) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((yia) this.b).a.getImageReceiver().y().D(false);
                    break;
                }
                break;
            case 15:
                v11.u((Activity) this.b, kh6.M0(2131744845, null));
                break;
            case 16:
                t5c t5cVar = ((Toolbar) this.b).f0;
                c87 c87Var = t5cVar != null ? t5cVar.b : null;
                if (c87Var != null) {
                    c87Var.collapseActionView();
                    break;
                }
                break;
            default:
                ((f8c) this.b).L0(true);
                break;
        }
    }
}
