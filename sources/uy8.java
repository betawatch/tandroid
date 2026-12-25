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
import org.telegram.tlgen.TLMethod_payments_applyGiftCode;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uy8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        cxc cxcVar;
        mn0 mn0Var;
        pz9 pz9Var;
        byte b = this.a;
        v6e v6eVar = null;
        boolean z = false;
        final byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ry8 ry8Var = (ry8) ((vy8) obj);
                xy8 xy8Var = ry8Var.e.s;
                wy8 wy8Var = (wy8) ry8Var.getTag(R.id.object_tag);
                if (wy8Var.b.size() > 15) {
                    boolean z2 = wy8Var.e;
                    wy8Var.e = !z2;
                    if (!z2) {
                        wy8Var.f = 10;
                    }
                    xy8Var.z0(ry8Var);
                    xy8Var.l1.X(true);
                    break;
                }
                break;
            case 1:
                PremiumPreviewFragment.C0();
                PremiumPreviewFragment.w0(((n19) obj).n2, null, "profile", null);
                break;
            case 2:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                x19 x19Var = (x19) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                x19 x19Var2 = premiumPreviewFragment.f;
                if (x19Var2 != null && (tL_premiumSubscriptionOption = x19Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str = yk0.h().f;
                    if (TextUtils.isEmpty(str)) {
                        to6.k("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        v6eVar = new v6e();
                        v6eVar.b = str;
                        v6eVar.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.w0(premiumPreviewFragment, x19Var, "settings", v6eVar);
                break;
            case 3:
                final a29 a29Var = (a29) obj;
                p8 p8Var = a29Var.K2;
                if (!p8Var.a.U) {
                    p8Var.b(true);
                    String str2 = a29Var.L2;
                    final byte b3 = 0;
                    cxc cxcVar2 = new cxc() { // from class: z19
                        @Override // cxc
                        public final void a(Object obj2) {
                            byte b4 = b3;
                            a29 a29Var2 = a29Var;
                            byte b5 = 0;
                            switch (b4) {
                                case 0:
                                    a29Var2.K2.b(false);
                                    a29Var2.dismiss();
                                    cn.h3(new y19(a29Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    a29Var2.K2.b(false);
                                    wp0.c((TLRPC.TL_error) obj2, (FrameLayout) a29Var2.b, a29Var2.K0, new y19(a29Var2, b5));
                                    break;
                            }
                        }
                    };
                    cxc cxcVar3 = new cxc() { // from class: z19
                        @Override // cxc
                        public final void a(Object obj2) {
                            byte b4 = b2;
                            a29 a29Var2 = a29Var;
                            byte b5 = 0;
                            switch (b4) {
                                case 0:
                                    a29Var2.K2.b(false);
                                    a29Var2.dismiss();
                                    cn.h3(new y19(a29Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    a29Var2.K2.b(false);
                                    wp0.c((TLRPC.TL_error) obj2, (FrameLayout) a29Var2.b, a29Var2.K0, new y19(a29Var2, b5));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
                    TLMethod_payments_applyGiftCode tLMethod_payments_applyGiftCode = new TLMethod_payments_applyGiftCode();
                    tLMethod_payments_applyGiftCode.slug = str2;
                    connectionsManager.sendRequest(tLMethod_payments_applyGiftCode, new fq0(cxcVar3, cxcVar2, b3), 2);
                    break;
                }
                break;
            case 4:
                ((d29) obj).dismiss();
                break;
            case 5:
                n29 n29Var = ((m29) obj).y;
                if (n29Var.r && (cxcVar = n29Var.f) != null) {
                    cxcVar.a(5);
                    break;
                }
                break;
            case 6:
                PrivacyControlActivity privacyControlActivity = ((r39) obj).d;
                privacyControlActivity.showDialog(new a19((e) privacyControlActivity, 27, false));
                break;
            case 7:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                hl2 hl2Var = (hl2) view;
                int intValue = ((Integer) hl2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.d0;
                boolean z3 = !zArr[intValue];
                zArr[intValue] = z3;
                hl2Var.c(z3, true);
                break;
            case 8:
                e49 e49Var = (e49) obj;
                if (!e49Var.a) {
                    if (e49Var.y != 0 || !e49Var.H) {
                        e49Var.a(false, true);
                        break;
                    } else {
                        ((Activity) e49Var.getContext()).startActivityForResult(((MediaProjectionManager) e49Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 9:
                b6d b6dVar = (b6d) obj;
                if (!b6dVar.a) {
                    if (b6dVar.x != 0) {
                        b6dVar.a(false, true);
                        break;
                    } else {
                        ((Activity) b6dVar.getContext()).startActivityForResult(((MediaProjectionManager) b6dVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 10:
                ((kc9) obj).dismiss();
                break;
            case 11:
                ae9 ae9Var = (ae9) obj;
                ProxyListActivity proxyListActivity = ae9Var.s;
                wwa wwaVar = ae9Var.d;
                he9 he9Var = new he9(null);
                he9Var.e = new qua[3];
                he9Var.f = new m4c[2];
                he9Var.s = new cj9[3];
                he9Var.H = 1.0f;
                he9Var.I = new float[2];
                he9Var.J = true;
                he9Var.P = new de9(he9Var, (byte) 0);
                he9Var.N = wwaVar;
                proxyListActivity.presentFragment(he9Var);
                break;
            case 12:
                ((tf9) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                break;
            case 13:
                fs9 fs9Var = (fs9) obj;
                d81 d81Var = fs9Var.s;
                if (d81Var.h0 && !d81Var.U) {
                    d81Var.setLoading(true);
                    gs9 gs9Var = fs9Var.w;
                    CharSequence text = ((TextView) fs9Var.h.b).getText();
                    byte[] bArr = fs9Var.d.option;
                    String charSequence = fs9Var.n.getText().toString();
                    int i = gs9.u1;
                    gs9Var.G0(text, bArr, charSequence);
                    break;
                }
                break;
            case 14:
                ds9 ds9Var = (ds9) ((hr0) obj).e;
                if (ds9Var != null) {
                    ds9Var.run();
                    break;
                }
                break;
            case 15:
                dw9 dw9Var = (dw9) obj;
                iy9 iy9Var = dw9Var.h;
                if (iy9Var != null && (mn0Var = dw9Var.f) != null) {
                    az9 az9Var = iy9Var.a;
                    if (az9.C3(mn0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mn0Var.b;
                        ox9 ox9Var = az9Var.U3;
                        if (ox9Var != null) {
                            ox9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        az9Var.j3.O(true);
                        ox9 ox9Var2 = az9Var.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.h();
                            break;
                        }
                    }
                }
                break;
            case 16:
                rz9 rz9Var = (rz9) obj;
                mn0 mn0Var2 = rz9Var.a;
                if (mn0Var2 != null && (pz9Var = rz9Var.K) != null) {
                    ((wy9) pz9Var).a.s3.G(mn0Var2);
                    break;
                }
                break;
            case 17:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    kaa kaaVar = saveToGallerySettingsActivity.c;
                    l.put(kaaVar.d, kaaVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                break;
            case 18:
                ((qba) obj).onBackPressed();
                break;
            case 19:
                ((w74) obj).f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            case 20:
                ((eq5) obj).dismiss();
                break;
            case 21:
                gda gdaVar = (gda) ((i01) obj).d;
                Activity activity = gdaVar.J;
                e eVar = gdaVar.K;
                int i2 = r91.l1;
                if (eVar != null && activity != null) {
                    final r91 r91Var = new r91(b2, activity, z);
                    r91Var.x0 = false;
                    r91Var.w0 = false;
                    int i3 = d7c.X5;
                    r91Var.H(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(d7c.d0(d7c.u0(d7c.c6, r91Var.K0), 1, -1));
                    f8c.s(imageView, d7c.sj, r91Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(R.drawable.ic_layer_close);
                    final Object[] objArr = null == true ? 1 : 0;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: lx3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = objArr;
                            r91 r91Var2 = r91Var;
                            switch (b4) {
                                case 0:
                                    r91Var2.dismiss();
                                    break;
                                default:
                                    r91Var2.dismiss();
                                    gx3 q = gx3.q(r91Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(v28.k5, new Object[0]);
                                    q.getMessagesStorage().a.b(new cx3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    int M = cn.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, eff.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    qlb qlbVar = new qlb(activity, r91Var.a);
                    qlbVar.setStickerNum(9);
                    qlbVar.getImageReceiver().L(1);
                    linearLayout.addView(qlbVar, eff.t(v28.u1, v28.u1, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = d7c.d5;
                    f8c.X(textView, i4, null);
                    yw2.q(20.0f, 1, 2131751269, textView, null);
                    linearLayout.addView(textView, eff.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    f8c.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(uo6.a0("DownloadedFilesMessage", null, 2131751268, new Object[0]));
                    linearLayout.addView(textView2, eff.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(cn.o());
                    textView3.setText(uo6.M0(2131748336, null));
                    f8c.X(textView3, d7c.Bi, null);
                    int M2 = cn.M(8.0f);
                    int i5 = d7c.xi;
                    int v0 = d7c.v0(null, i5, false);
                    int p = mr2.p(d7c.v0(null, i3, false), v28.E1);
                    k3a h0 = d7c.h0(M2, M2, M2, M2, v0, p, p);
                    b8c M3 = f8c.M(i5);
                    b8c g = f8c.g(i3, v28.E1);
                    textView3.setBackground(h0);
                    f8c.j(textView3, h0, M3, g, null);
                    linearLayout.addView(textView3, eff.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(cn.o());
                    textView4.setText(uo6.M0(2131752016, null));
                    f8c.X(textView4, i5, null);
                    int M4 = cn.M(8.0f);
                    int p2 = mr2.p(d7c.v0(null, i5, false), v28.E1);
                    k3a h02 = d7c.h0(M4, M4, M4, M4, 0, p2, p2);
                    b8c g2 = f8c.g(i5, v28.E1);
                    textView4.setBackground(h02);
                    f8c.j(textView4, h02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, eff.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    r91Var.Q = nestedScrollView;
                    textView3.setOnClickListener(new wk3(r91Var, eVar, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: lx3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = b2;
                            r91 r91Var2 = r91Var;
                            switch (b4) {
                                case 0:
                                    r91Var2.dismiss();
                                    break;
                                default:
                                    r91Var2.dismiss();
                                    gx3 q = gx3.q(r91Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(v28.k5, new Object[0]);
                                    q.getMessagesStorage().a.b(new cx3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    r91Var.show();
                    break;
                }
                break;
            case 22:
                ad adVar = ((ida) obj).d;
                adVar.setText("");
                cn.I3(adVar);
                break;
            case 23:
                new a19(((uda) obj).b, 24, true).show();
                break;
            case 24:
                ((sea) obj).R(false);
                break;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                qh7 qh7Var = secretMediaViewer.j0;
                if (qh7Var != null) {
                    TLRPC.Message message = qh7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        ss5 ss5Var = secretMediaViewer.r;
                        if (!ss5Var.c0) {
                            secretMediaViewer.m();
                            break;
                        } else {
                            ss5Var.f(true);
                            break;
                        }
                    }
                }
                break;
            case 26:
                ((lx0) obj).finishFragment();
                break;
            case 27:
                mja mjaVar = (mja) obj;
                if (mjaVar.U1 instanceof TLRPC.User) {
                    d81 d81Var2 = mjaVar.b2;
                    if (!d81Var2.U) {
                        d81Var2.setLoading(true);
                        mjaVar.U0((TLRPC.User) mjaVar.U1, null, null);
                        break;
                    }
                }
                break;
            case 28:
                Runnable runnable = ((ika) obj).e;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                ula ulaVar = (ula) obj;
                kl klVar = ulaVar.x1.a;
                kl klVar2 = kl.b;
                if (klVar == klVar2) {
                    klVar2 = kl.a;
                }
                ulaVar.A0(jl.j(0L, klVar2), true, false, true);
                ulaVar.l1.setText("");
                break;
        }
    }
}
