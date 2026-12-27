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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class py8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ py8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        ege egeVar;
        jn0 jn0Var;
        jz9 jz9Var;
        byte b = this.a;
        wpf wpfVar = null;
        boolean z = false;
        final byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                my8 my8Var = (my8) ((qy8) obj);
                sy8 sy8Var = my8Var.e.s;
                ry8 ry8Var = (ry8) my8Var.getTag(R.id.object_tag);
                if (ry8Var.b.size() > 15) {
                    boolean z2 = ry8Var.e;
                    ry8Var.e = !z2;
                    if (!z2) {
                        ry8Var.f = 10;
                    }
                    sy8Var.z0(my8Var);
                    sy8Var.l1.X(true);
                    break;
                }
                break;
            case 1:
                PremiumPreviewFragment.C0();
                PremiumPreviewFragment.w0(((j19) obj).n2, null, "profile", null);
                break;
            case 2:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                t19 t19Var = (t19) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                t19 t19Var2 = premiumPreviewFragment.f;
                if (t19Var2 != null && (tL_premiumSubscriptionOption = t19Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str = vk0.h().f;
                    if (TextUtils.isEmpty(str)) {
                        no6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        wpfVar = new wpf();
                        wpfVar.b = str;
                        wpfVar.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.w0(premiumPreviewFragment, t19Var, "settings", wpfVar);
                break;
            case 3:
                final w19 w19Var = (w19) obj;
                p8 p8Var = w19Var.K2;
                if (!p8Var.a.U) {
                    p8Var.b(true);
                    String str2 = w19Var.L2;
                    final byte b3 = 0;
                    ege egeVar2 = new ege() { // from class: v19
                        @Override // ege
                        public final void a(Object obj2) {
                            byte b4 = b3;
                            w19 w19Var2 = w19Var;
                            byte b5 = 0;
                            switch (b4) {
                                case 0:
                                    w19Var2.K2.b(false);
                                    w19Var2.dismiss();
                                    an.i3(new u19(w19Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    w19Var2.K2.b(false);
                                    tp0.c((TLRPC.TL_error) obj2, (FrameLayout) w19Var2.b, w19Var2.K0, new u19(w19Var2, b5));
                                    break;
                            }
                        }
                    };
                    ege egeVar3 = new ege() { // from class: v19
                        @Override // ege
                        public final void a(Object obj2) {
                            byte b4 = b2;
                            w19 w19Var2 = w19Var;
                            byte b5 = 0;
                            switch (b4) {
                                case 0:
                                    w19Var2.K2.b(false);
                                    w19Var2.dismiss();
                                    an.i3(new u19(w19Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    w19Var2.K2.b(false);
                                    tp0.c((TLRPC.TL_error) obj2, (FrameLayout) w19Var2.b, w19Var2.K0, new u19(w19Var2, b5));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
                    gbd gbdVar = new gbd();
                    gbdVar.slug = str2;
                    connectionsManager.sendRequest(gbdVar, new cq0(egeVar3, egeVar2, b3), 2);
                    break;
                }
                break;
            case 4:
                ((z19) obj).dismiss();
                break;
            case 5:
                j29 j29Var = ((i29) obj).y;
                if (j29Var.r && (egeVar = j29Var.f) != null) {
                    egeVar.a(5);
                    break;
                }
                break;
            case 6:
                PrivacyControlActivity privacyControlActivity = ((m39) obj).d;
                privacyControlActivity.showDialog(new w09((e) privacyControlActivity, 27, false));
                break;
            case 7:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                zk2 zk2Var = (zk2) view;
                int intValue = ((Integer) zk2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.d0;
                boolean z3 = !zArr[intValue];
                zArr[intValue] = z3;
                zk2Var.c(z3, true);
                break;
            case 8:
                z39 z39Var = (z39) obj;
                if (!z39Var.a) {
                    if (z39Var.y != 0 || !z39Var.H) {
                        z39Var.a(false, true);
                        break;
                    } else {
                        ((Activity) z39Var.getContext()).startActivityForResult(((MediaProjectionManager) z39Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 9:
                dpe dpeVar = (dpe) obj;
                if (!dpeVar.a) {
                    if (dpeVar.x != 0) {
                        dpeVar.a(false, true);
                        break;
                    } else {
                        ((Activity) dpeVar.getContext()).startActivityForResult(((MediaProjectionManager) dpeVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 10:
                ((gc9) obj).dismiss();
                break;
            case 11:
                wd9 wd9Var = (wd9) obj;
                ProxyListActivity proxyListActivity = wd9Var.s;
                owa owaVar = wd9Var.d;
                de9 de9Var = new de9(null);
                de9Var.e = new iua[3];
                de9Var.f = new ond[2];
                de9Var.s = new xi9[3];
                de9Var.H = 1.0f;
                de9Var.I = new float[2];
                de9Var.J = true;
                de9Var.P = new zd9(de9Var, (byte) 0);
                de9Var.N = owaVar;
                proxyListActivity.presentFragment(de9Var);
                break;
            case 12:
                ((of9) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                break;
            case 13:
                zr9 zr9Var = (zr9) obj;
                y71 y71Var = zr9Var.s;
                if (y71Var.h0 && !y71Var.U) {
                    y71Var.setLoading(true);
                    as9 as9Var = zr9Var.w;
                    CharSequence text = ((TextView) zr9Var.h.b).getText();
                    byte[] bArr = zr9Var.d.option;
                    String charSequence = zr9Var.n.getText().toString();
                    int i = as9.u1;
                    as9Var.G0(text, bArr, charSequence);
                    break;
                }
                break;
            case 14:
                yr9 yr9Var = (yr9) ((dr0) obj).e;
                if (yr9Var != null) {
                    yr9Var.run();
                    break;
                }
                break;
            case 15:
                xv9 xv9Var = (xv9) obj;
                dy9 dy9Var = xv9Var.h;
                if (dy9Var != null && (jn0Var = xv9Var.f) != null) {
                    uy9 uy9Var = dy9Var.a;
                    if (uy9.C3(jn0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jn0Var.b;
                        jx9 jx9Var = uy9Var.U3;
                        if (jx9Var != null) {
                            jx9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        uy9Var.j3.O(true);
                        jx9 jx9Var2 = uy9Var.U3;
                        if (jx9Var2 != null) {
                            jx9Var2.h();
                            break;
                        }
                    }
                }
                break;
            case 16:
                lz9 lz9Var = (lz9) obj;
                jn0 jn0Var2 = lz9Var.a;
                if (jn0Var2 != null && (jz9Var = lz9Var.K) != null) {
                    ((qy9) jz9Var).a.s3.f0(jn0Var2);
                    break;
                }
                break;
            case 17:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    daa daaVar = saveToGallerySettingsActivity.c;
                    l.put(daaVar.d, daaVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                break;
            case 18:
                ((jba) obj).onBackPressed();
                break;
            case 19:
                ((r74) obj).f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            case 20:
                ((xp5) obj).dismiss();
                break;
            case 21:
                zca zcaVar = (zca) ((zc) obj).d;
                Activity activity = zcaVar.J;
                e eVar = zcaVar.K;
                int i2 = m91.l1;
                if (eVar != null && activity != null) {
                    final m91 m91Var = new m91(b2, activity, z);
                    m91Var.x0 = false;
                    m91Var.w0 = false;
                    int i3 = fqd.X5;
                    m91Var.G(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(fqd.d0(fqd.u0(fqd.c6, m91Var.K0), 1, -1));
                    hrd.s(imageView, fqd.sj, m91Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(R.drawable.ic_layer_close);
                    final Object[] objArr = null == true ? 1 : 0;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: gx3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = objArr;
                            m91 m91Var2 = m91Var;
                            switch (b4) {
                                case 0:
                                    m91Var2.dismiss();
                                    break;
                                default:
                                    m91Var2.dismiss();
                                    bx3 q = bx3.q(m91Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(q28.k5, new Object[0]);
                                    q.getMessagesStorage().a.b(new xw3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    int M = an.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, hyg.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    jlb jlbVar = new jlb(activity, m91Var.a);
                    jlbVar.setStickerNum(9);
                    jlbVar.getImageReceiver().L(1);
                    linearLayout.addView(jlbVar, hyg.t(q28.u1, q28.u1, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = fqd.d5;
                    hrd.X(textView, i4, null);
                    rw2.q(20.0f, 1, 2131751269, textView, null);
                    linearLayout.addView(textView, hyg.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    hrd.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(oo6.a0("DownloadedFilesMessage", null, 2131751268, new Object[0]));
                    linearLayout.addView(textView2, hyg.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(an.o());
                    textView3.setText(oo6.M0(2131748336, null));
                    hrd.X(textView3, fqd.Bi, null);
                    int M2 = an.M(8.0f);
                    int i5 = fqd.xi;
                    int v0 = fqd.v0(null, i5, false);
                    int p = fr2.p(fqd.v0(null, i3, false), q28.E1);
                    f3a h0 = fqd.h0(M2, M2, M2, M2, v0, p, p);
                    drd M3 = hrd.M(i5);
                    drd g = hrd.g(i3, q28.E1);
                    textView3.setBackground(h0);
                    hrd.j(textView3, h0, M3, g, null);
                    linearLayout.addView(textView3, hyg.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(an.o());
                    textView4.setText(oo6.M0(2131752016, null));
                    hrd.X(textView4, i5, null);
                    int M4 = an.M(8.0f);
                    int p2 = fr2.p(fqd.v0(null, i5, false), q28.E1);
                    f3a h02 = fqd.h0(M4, M4, M4, M4, 0, p2, p2);
                    drd g2 = hrd.g(i5, q28.E1);
                    textView4.setBackground(h02);
                    hrd.j(textView4, h02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, hyg.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    m91Var.Q = nestedScrollView;
                    textView3.setOnClickListener(new pk3(m91Var, eVar, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: gx3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = b2;
                            m91 m91Var2 = m91Var;
                            switch (b4) {
                                case 0:
                                    m91Var2.dismiss();
                                    break;
                                default:
                                    m91Var2.dismiss();
                                    bx3 q = bx3.q(m91Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(q28.k5, new Object[0]);
                                    q.getMessagesStorage().a.b(new xw3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    m91Var.show();
                    break;
                }
                break;
            case 22:
                ad adVar = ((bda) obj).d;
                adVar.setText("");
                an.J3(adVar);
                break;
            case 23:
                new w09(((nda) obj).b, 24, true).show();
                break;
            case 24:
                ((lea) obj).R(false);
                break;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                hh7 hh7Var = secretMediaViewer.j0;
                if (hh7Var != null) {
                    TLRPC.Message message = hh7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        ls5 ls5Var = secretMediaViewer.r;
                        if (!ls5Var.c0) {
                            secretMediaViewer.m();
                            break;
                        } else {
                            ls5Var.f(true);
                            break;
                        }
                    }
                }
                break;
            case 26:
                ((hx0) obj).finishFragment();
                break;
            case 27:
                fja fjaVar = (fja) obj;
                if (fjaVar.U1 instanceof TLRPC.User) {
                    y71 y71Var2 = fjaVar.b2;
                    if (!y71Var2.U) {
                        y71Var2.setLoading(true);
                        fjaVar.U0((TLRPC.User) fjaVar.U1, null, null);
                        break;
                    }
                }
                break;
            case 28:
                Runnable runnable = ((bka) obj).e;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                mla mlaVar = (mla) obj;
                il ilVar = mlaVar.x1.a;
                il ilVar2 = il.b;
                if (ilVar == ilVar2) {
                    ilVar2 = il.a;
                }
                mlaVar.A0(hl.j(0L, ilVar2), true, false, true);
                mlaVar.l1.setText("");
                break;
        }
    }
}
