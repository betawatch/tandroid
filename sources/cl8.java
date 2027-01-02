// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.media.projection.MediaProjectionManager;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cl8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        apc apcVar;
        xjf xjfVar;
        em0 em0Var;
        aj9 aj9Var;
        byte b = this.a;
        vsg vsgVar = null;
        boolean z = false;
        final byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                zk8 zk8Var = (zk8) obj;
                el8 el8Var = (el8) zk8Var.e.w;
                dl8 dl8Var = (dl8) zk8Var.getTag(R.id.object_tag);
                if (dl8Var.b.size() > 15) {
                    boolean z2 = dl8Var.e;
                    dl8Var.e = !z2;
                    if (!z2) {
                        dl8Var.f = 10;
                    }
                    el8Var.z0(zk8Var);
                    el8Var.l1.X(true);
                    break;
                }
                break;
            case 1:
                PremiumPreviewFragment.C0();
                PremiumPreviewFragment.w0(((sn8) obj).n2, null, "profile", null);
                break;
            case 2:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ao8 ao8Var = (ao8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                ao8 ao8Var2 = premiumPreviewFragment.f;
                if (ao8Var2 != null && (apcVar = ao8Var2.a) != null && apcVar.transaction != null) {
                    String str = vj0.h().f;
                    if (TextUtils.isEmpty(str)) {
                        ld6.l("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        vsgVar = new vsg();
                        vsgVar.b = str;
                        vsgVar.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.w0(premiumPreviewFragment, ao8Var, "settings", vsgVar);
                break;
            case 3:
                final do8 do8Var = (do8) obj;
                p8 p8Var = do8Var.K2;
                if (!p8Var.a.U) {
                    p8Var.b(true);
                    String str2 = do8Var.L2;
                    final byte b3 = 0;
                    xjf xjfVar2 = new xjf() { // from class: co8
                        @Override // xjf
                        public final void a(Object obj2) {
                            byte b4 = b3;
                            do8 do8Var2 = do8Var;
                            byte b5 = 0;
                            switch (b4) {
                                case 0:
                                    do8Var2.K2.b(false);
                                    do8Var2.dismiss();
                                    pm.i3(new bo8(do8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    do8Var2.K2.b(false);
                                    q3h.c((bvb) obj2, (FrameLayout) do8Var2.b, do8Var2.K0, new bo8(do8Var2, b5));
                                    break;
                            }
                        }
                    };
                    xjf xjfVar3 = new xjf() { // from class: co8
                        @Override // xjf
                        public final void a(Object obj2) {
                            byte b4 = b2;
                            do8 do8Var2 = do8Var;
                            byte b5 = 0;
                            switch (b4) {
                                case 0:
                                    do8Var2.K2.b(false);
                                    do8Var2.dismiss();
                                    pm.i3(new bo8(do8Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    do8Var2.K2.b(false);
                                    q3h.c((bvb) obj2, (FrameLayout) do8Var2.b, do8Var2.K0, new bo8(do8Var2, b5));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
                    uge ugeVar = new uge();
                    ugeVar.slug = str2;
                    connectionsManager.sendRequest(ugeVar, new uo0(xjfVar3, xjfVar2, b3), 2);
                    break;
                }
                break;
            case 4:
                ((fo8) obj).dismiss();
                break;
            case 5:
                no8 no8Var = ((mo8) obj).y;
                if (no8Var.r && (xjfVar = no8Var.f) != null) {
                    xjfVar.a(5);
                    break;
                }
                break;
            case 6:
                PrivacyControlActivity privacyControlActivity = ((qp8) obj).d;
                privacyControlActivity.showDialog(new gn8((e) privacyControlActivity, 27, false));
                break;
            case 7:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                gg2 gg2Var = (gg2) view;
                int intValue = ((Integer) gg2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.d0;
                boolean z3 = !zArr[intValue];
                zArr[intValue] = z3;
                gg2Var.c(z3, true);
                break;
            case 8:
                zp8 zp8Var = (zp8) obj;
                if (!zp8Var.a) {
                    if (zp8Var.y != 0 || !zp8Var.H) {
                        zp8Var.a(false, true);
                        break;
                    } else {
                        ((Activity) zp8Var.getContext()).startActivityForResult(((MediaProjectionManager) zp8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 9:
                gtf gtfVar = (gtf) obj;
                if (!gtfVar.a) {
                    if (gtfVar.x != 0) {
                        gtfVar.a(false, true);
                        break;
                    } else {
                        ((Activity) gtfVar.getContext()).startActivityForResult(((MediaProjectionManager) gtfVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 10:
                ((lx8) obj).dismiss();
                break;
            case 11:
                xy8 xy8Var = (xy8) obj;
                ProxyListActivity proxyListActivity = xy8Var.s;
                xda xdaVar = xy8Var.d;
                ez8 ez8Var = new ez8(null);
                ez8Var.e = new uba[3];
                ez8Var.f = new mse[2];
                ez8Var.s = new t39[3];
                ez8Var.H = 1.0f;
                ez8Var.I = new float[2];
                ez8Var.J = true;
                ez8Var.P = new az8(ez8Var, (byte) 0);
                ez8Var.N = xdaVar;
                proxyListActivity.presentFragment(ez8Var);
                break;
            case 12:
                ((h19) ((p09) obj).c.b.b).presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                break;
            case 13:
                hc9 hc9Var = (hc9) obj;
                e61 e61Var = hc9Var.s;
                if (e61Var.h0 && !e61Var.U) {
                    e61Var.setLoading(true);
                    ic9 ic9Var = hc9Var.w;
                    CharSequence text = ((TextView) hc9Var.h.b).getText();
                    byte[] bArr = hc9Var.d.option;
                    String charSequence = hc9Var.n.getText().toString();
                    int i = ic9.u1;
                    ic9Var.G0(text, bArr, charSequence);
                    break;
                }
                break;
            case 14:
                gc9 gc9Var = (gc9) ((up0) obj).e;
                if (gc9Var != null) {
                    gc9Var.run();
                    break;
                }
                break;
            case 15:
                zf9 zf9Var = (zf9) obj;
                zh9 zh9Var = zf9Var.h;
                if (zh9Var != null && (em0Var = zf9Var.f) != null) {
                    ni9 ni9Var = zh9Var.a;
                    if (ni9.C3(em0Var)) {
                        ejc ejcVar = (ejc) em0Var.b;
                        gh9 gh9Var = ni9Var.U3;
                        if (gh9Var != null) {
                            gh9Var.d();
                        }
                        ejcVar.open = !ejcVar.open;
                        ni9Var.j3.O(true);
                        gh9 gh9Var2 = ni9Var.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.h();
                            break;
                        }
                    }
                }
                break;
            case 16:
                cj9 cj9Var = (cj9) obj;
                em0 em0Var2 = cj9Var.a;
                if (em0Var2 != null && (aj9Var = cj9Var.K) != null) {
                    ((li9) aj9Var).a.s3.y(em0Var2);
                    break;
                }
                break;
            case 17:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    zs9 zs9Var = saveToGallerySettingsActivity.c;
                    l.put(zs9Var.d, zs9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                break;
            case 18:
                ((fu9) obj).onBackPressed();
                break;
            case 19:
                ((s04) obj).f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            case 20:
                ((pf5) obj).dismiss();
                break;
            case 21:
                rv9 rv9Var = (rv9) ((xc) obj).d;
                Activity activity = rv9Var.J;
                e eVar = rv9Var.K;
                int i2 = r71.l1;
                if (eVar != null && activity != null) {
                    final r71 r71Var = new r71(b2, activity, z);
                    r71Var.x0 = false;
                    r71Var.w0 = false;
                    int i3 = eve.X5;
                    r71Var.G(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(eve.d0(eve.u0(eve.c6, r71Var.K0), 1, -1));
                    fwe.s(imageView, eve.sj, r71Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(R.drawable.ic_layer_close);
                    final Object[] objArr = null == true ? 1 : 0;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: hr3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = objArr;
                            r71 r71Var2 = r71Var;
                            switch (b4) {
                                case 0:
                                    r71Var2.dismiss();
                                    break;
                                default:
                                    r71Var2.dismiss();
                                    cr3 q = cr3.q(r71Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(jq7.k5, new Object[0]);
                                    q.getMessagesStorage().a.b(new xq3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    int M = pm.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, f2i.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    s0b s0bVar = new s0b(activity, r71Var.a);
                    s0bVar.setStickerNum(9);
                    s0bVar.getImageReceiver().L(1);
                    linearLayout.addView(s0bVar, f2i.t(jq7.u1, jq7.u1, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = eve.d5;
                    fwe.X(textView, i4, null);
                    s98.l(20.0f, 1, 2131751269, textView, null);
                    linearLayout.addView(textView, f2i.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    fwe.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(md6.a0("DownloadedFilesMessage", null, 2131751268, new Object[0]));
                    linearLayout.addView(textView2, f2i.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(pm.o());
                    textView3.setText(md6.M0(2131748303, null));
                    fwe.X(textView3, eve.Bi, null);
                    int M2 = pm.M(8.0f);
                    int i5 = eve.xi;
                    int v0 = eve.v0(null, i5, false);
                    int p = im2.p(eve.v0(null, i3, false), jq7.E1);
                    km9 h0 = eve.h0(M2, M2, M2, M2, v0, p, p);
                    bwe M3 = fwe.M(i5);
                    bwe g = fwe.g(i3, jq7.E1);
                    textView3.setBackground(h0);
                    fwe.j(textView3, h0, M3, g, null);
                    linearLayout.addView(textView3, f2i.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(pm.o());
                    textView4.setText(md6.M0(2131752016, null));
                    fwe.X(textView4, i5, null);
                    int M4 = pm.M(8.0f);
                    int p2 = im2.p(eve.v0(null, i5, false), jq7.E1);
                    km9 h02 = eve.h0(M4, M4, M4, M4, 0, p2, p2);
                    bwe g2 = fwe.g(i5, jq7.E1);
                    textView4.setBackground(h02);
                    fwe.j(textView4, h02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, f2i.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    r71Var.Q = nestedScrollView;
                    textView3.setOnClickListener(new sf3(r71Var, eVar, (byte) 7));
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: hr3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = b2;
                            r71 r71Var2 = r71Var;
                            switch (b4) {
                                case 0:
                                    r71Var2.dismiss();
                                    break;
                                default:
                                    r71Var2.dismiss();
                                    cr3 q = cr3.q(r71Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(jq7.k5, new Object[0]);
                                    q.getMessagesStorage().a.b(new xq3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    r71Var.show();
                    break;
                }
                break;
            case 22:
                yc ycVar = ((tv9) obj).d;
                ycVar.setText("");
                pm.J3(ycVar);
                break;
            case 23:
                new gn8(((dw9) obj).b, 24, true).show();
                break;
            case 24:
                ((bx9) obj).R(false);
                break;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                n57 n57Var = secretMediaViewer.j0;
                if (n57Var != null) {
                    a9c a9cVar = n57Var.k;
                    if (a9cVar.destroyTime != 0 || a9cVar.ttl == Integer.MAX_VALUE) {
                        yh5 yh5Var = secretMediaViewer.r;
                        if (!yh5Var.c0) {
                            secretMediaViewer.m();
                            break;
                        } else {
                            yh5Var.f(true);
                            break;
                        }
                    }
                }
                break;
            case 26:
                ((sv0) obj).finishFragment();
                break;
            case 27:
                m1a m1aVar = (m1a) obj;
                if (m1aVar.U1 instanceof w8d) {
                    e61 e61Var2 = m1aVar.b2;
                    if (!e61Var2.U) {
                        e61Var2.setLoading(true);
                        m1aVar.U0((w8d) m1aVar.U1, null, null);
                        break;
                    }
                }
                break;
            case 28:
                Runnable runnable = ((h2a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                q3a q3aVar = (q3a) obj;
                xk xkVar = q3aVar.x1.a;
                xk xkVar2 = xk.b;
                if (xkVar == xkVar2) {
                    xkVar2 = xk.a;
                }
                q3aVar.A0(wk.j(0L, xkVar2), true, false, true);
                q3aVar.l1.setText("");
                break;
        }
    }
}
