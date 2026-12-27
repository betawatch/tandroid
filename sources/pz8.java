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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pz8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption;
        qhe qheVar;
        jn0 jn0Var;
        j0a j0aVar;
        byte b = this.a;
        lrf lrfVar = null;
        boolean z = false;
        final byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                mz8 mz8Var = (mz8) ((qz8) obj);
                sz8 sz8Var = mz8Var.e.s;
                rz8 rz8Var = (rz8) mz8Var.getTag(R.id.object_tag);
                if (rz8Var.b.size() > 15) {
                    boolean z2 = rz8Var.e;
                    rz8Var.e = !z2;
                    if (!z2) {
                        rz8Var.f = 10;
                    }
                    sz8Var.z0(mz8Var);
                    sz8Var.l1.X(true);
                    break;
                }
                break;
            case 1:
                PremiumPreviewFragment.C0();
                PremiumPreviewFragment.w0(((j29) obj).n2, null, "profile", null);
                break;
            case 2:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                t29 t29Var = (t29) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                t29 t29Var2 = premiumPreviewFragment.f;
                if (t29Var2 != null && (tL_premiumSubscriptionOption = t29Var2.a) != null && tL_premiumSubscriptionOption.transaction != null) {
                    String str = vk0.h().f;
                    if (TextUtils.isEmpty(str)) {
                        po6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        break;
                    } else {
                        lrfVar = new lrf();
                        lrfVar.b = str;
                        lrfVar.a = (byte) 5;
                    }
                }
                PremiumPreviewFragment.w0(premiumPreviewFragment, t29Var, "settings", lrfVar);
                break;
            case 3:
                final w29 w29Var = (w29) obj;
                p8 p8Var = w29Var.K2;
                if (!p8Var.a.U) {
                    p8Var.b(true);
                    String str2 = w29Var.L2;
                    final byte b3 = 0;
                    qhe qheVar2 = new qhe() { // from class: v29
                        @Override // qhe
                        public final void a(Object obj2) {
                            byte b4 = b3;
                            w29 w29Var2 = w29Var;
                            byte b5 = 0;
                            switch (b4) {
                                case 0:
                                    w29Var2.K2.b(false);
                                    w29Var2.dismiss();
                                    an.i3(new u29(w29Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    w29Var2.K2.b(false);
                                    tp0.c((TLRPC.TL_error) obj2, (FrameLayout) w29Var2.b, w29Var2.K0, new u29(w29Var2, b5));
                                    break;
                            }
                        }
                    };
                    qhe qheVar3 = new qhe() { // from class: v29
                        @Override // qhe
                        public final void a(Object obj2) {
                            byte b4 = b2;
                            w29 w29Var2 = w29Var;
                            byte b5 = 0;
                            switch (b4) {
                                case 0:
                                    w29Var2.K2.b(false);
                                    w29Var2.dismiss();
                                    an.i3(new u29(w29Var2, (byte) 1), 200L);
                                    break;
                                default:
                                    w29Var2.K2.b(false);
                                    tp0.c((TLRPC.TL_error) obj2, (FrameLayout) w29Var2.b, w29Var2.K0, new u29(w29Var2, b5));
                                    break;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
                    qcd qcdVar = new qcd();
                    qcdVar.slug = str2;
                    connectionsManager.sendRequest(qcdVar, new cq0(qheVar3, qheVar2, b3), 2);
                    break;
                }
                break;
            case 4:
                ((z29) obj).dismiss();
                break;
            case 5:
                j39 j39Var = ((i39) obj).y;
                if (j39Var.r && (qheVar = j39Var.f) != null) {
                    qheVar.a(5);
                    break;
                }
                break;
            case 6:
                PrivacyControlActivity privacyControlActivity = ((m49) obj).d;
                privacyControlActivity.showDialog(new w19((e) privacyControlActivity, 27, false));
                break;
            case 7:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                al2 al2Var = (al2) view;
                int intValue = ((Integer) al2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.d0;
                boolean z3 = !zArr[intValue];
                zArr[intValue] = z3;
                al2Var.c(z3, true);
                break;
            case 8:
                y49 y49Var = (y49) obj;
                if (!y49Var.a) {
                    if (y49Var.y != 0 || !y49Var.H) {
                        y49Var.a(false, true);
                        break;
                    } else {
                        ((Activity) y49Var.getContext()).startActivityForResult(((MediaProjectionManager) y49Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 9:
                sqe sqeVar = (sqe) obj;
                if (!sqeVar.a) {
                    if (sqeVar.x != 0) {
                        sqeVar.a(false, true);
                        break;
                    } else {
                        ((Activity) sqeVar.getContext()).startActivityForResult(((MediaProjectionManager) sqeVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 10:
                ((gd9) obj).dismiss();
                break;
            case 11:
                we9 we9Var = (we9) obj;
                ProxyListActivity proxyListActivity = we9Var.s;
                oxa oxaVar = we9Var.d;
                df9 df9Var = new df9(null);
                df9Var.e = new iva[3];
                df9Var.f = new xod[2];
                df9Var.s = new xj9[3];
                df9Var.H = 1.0f;
                df9Var.I = new float[2];
                df9Var.J = true;
                df9Var.P = new ze9(df9Var, (byte) 0);
                df9Var.N = oxaVar;
                proxyListActivity.presentFragment(df9Var);
                break;
            case 12:
                ((og9) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                break;
            case 13:
                ys9 ys9Var = (ys9) obj;
                z71 z71Var = ys9Var.s;
                if (z71Var.h0 && !z71Var.U) {
                    z71Var.setLoading(true);
                    zs9 zs9Var = ys9Var.w;
                    CharSequence text = ((TextView) ys9Var.h.b).getText();
                    byte[] bArr = ys9Var.d.option;
                    String charSequence = ys9Var.n.getText().toString();
                    int i = zs9.u1;
                    zs9Var.G0(text, bArr, charSequence);
                    break;
                }
                break;
            case 14:
                xs9 xs9Var = (xs9) ((dr0) obj).e;
                if (xs9Var != null) {
                    xs9Var.run();
                    break;
                }
                break;
            case 15:
                ww9 ww9Var = (ww9) obj;
                dz9 dz9Var = ww9Var.h;
                if (dz9Var != null && (jn0Var = ww9Var.f) != null) {
                    uz9 uz9Var = dz9Var.a;
                    if (uz9.C3(jn0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jn0Var.b;
                        iy9 iy9Var = uz9Var.U3;
                        if (iy9Var != null) {
                            iy9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        uz9Var.j3.O(true);
                        iy9 iy9Var2 = uz9Var.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.h();
                            break;
                        }
                    }
                }
                break;
            case 16:
                l0a l0aVar = (l0a) obj;
                jn0 jn0Var2 = l0aVar.a;
                if (jn0Var2 != null && (j0aVar = l0aVar.K) != null) {
                    ((qz9) j0aVar).a.s3.f0(jn0Var2);
                    break;
                }
                break;
            case 17:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    cba cbaVar = saveToGallerySettingsActivity.c;
                    l.put(cbaVar.d, cbaVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                break;
            case 18:
                ((ica) obj).onBackPressed();
                break;
            case 19:
                ((s74) obj).f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            case 20:
                ((zp5) obj).dismiss();
                break;
            case 21:
                yda ydaVar = (yda) ((zc) obj).d;
                Activity activity = ydaVar.J;
                e eVar = ydaVar.K;
                int i2 = n91.l1;
                if (eVar != null && activity != null) {
                    final n91 n91Var = new n91(b2, activity, z);
                    n91Var.x0 = false;
                    n91Var.w0 = false;
                    int i3 = ord.X5;
                    n91Var.G(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(ord.d0(ord.u0(ord.c6, n91Var.K0), 1, -1));
                    qsd.s(imageView, ord.sj, n91Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(R.drawable.ic_layer_close);
                    final Object[] objArr = null == true ? 1 : 0;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: hx3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = objArr;
                            n91 n91Var2 = n91Var;
                            switch (b4) {
                                case 0:
                                    n91Var2.dismiss();
                                    break;
                                default:
                                    n91Var2.dismiss();
                                    cx3 q = cx3.q(n91Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(e38.k5, new Object[0]);
                                    q.getMessagesStorage().a.b(new yw3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    int M = an.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, tzg.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    imb imbVar = new imb(activity, n91Var.a);
                    imbVar.setStickerNum(9);
                    imbVar.getImageReceiver().L(1);
                    linearLayout.addView(imbVar, tzg.t(e38.u1, e38.u1, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = ord.d5;
                    qsd.X(textView, i4, null);
                    sw2.q(20.0f, 1, 2131751269, textView, null);
                    linearLayout.addView(textView, tzg.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    qsd.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(qo6.a0("DownloadedFilesMessage", null, 2131751268, new Object[0]));
                    linearLayout.addView(textView2, tzg.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(an.o());
                    textView3.setText(qo6.M0(2131748336, null));
                    qsd.X(textView3, ord.Bi, null);
                    int M2 = an.M(8.0f);
                    int i5 = ord.xi;
                    int v0 = ord.v0(null, i5, false);
                    int p = gr2.p(ord.v0(null, i3, false), e38.E1);
                    e4a h0 = ord.h0(M2, M2, M2, M2, v0, p, p);
                    msd M3 = qsd.M(i5);
                    msd g = qsd.g(i3, e38.E1);
                    textView3.setBackground(h0);
                    qsd.j(textView3, h0, M3, g, null);
                    linearLayout.addView(textView3, tzg.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(an.o());
                    textView4.setText(qo6.M0(2131752016, null));
                    qsd.X(textView4, i5, null);
                    int M4 = an.M(8.0f);
                    int p2 = gr2.p(ord.v0(null, i5, false), e38.E1);
                    e4a h02 = ord.h0(M4, M4, M4, M4, 0, p2, p2);
                    msd g2 = qsd.g(i5, e38.E1);
                    textView4.setBackground(h02);
                    qsd.j(textView4, h02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, tzg.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    n91Var.Q = nestedScrollView;
                    textView3.setOnClickListener(new qk3(n91Var, eVar, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: hx3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = b2;
                            n91 n91Var2 = n91Var;
                            switch (b4) {
                                case 0:
                                    n91Var2.dismiss();
                                    break;
                                default:
                                    n91Var2.dismiss();
                                    cx3 q = cx3.q(n91Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(e38.k5, new Object[0]);
                                    q.getMessagesStorage().a.b(new yw3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    n91Var.show();
                    break;
                }
                break;
            case 22:
                ad adVar = ((aea) obj).d;
                adVar.setText("");
                an.J3(adVar);
                break;
            case 23:
                new w19(((mea) obj).b, 24, true).show();
                break;
            case 24:
                ((kfa) obj).R(false);
                break;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                vh7 vh7Var = secretMediaViewer.j0;
                if (vh7Var != null) {
                    TLRPC.Message message = vh7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        ns5 ns5Var = secretMediaViewer.r;
                        if (!ns5Var.c0) {
                            secretMediaViewer.m();
                            break;
                        } else {
                            ns5Var.f(true);
                            break;
                        }
                    }
                }
                break;
            case 26:
                ((hx0) obj).finishFragment();
                break;
            case 27:
                gka gkaVar = (gka) obj;
                if (gkaVar.U1 instanceof TLRPC.User) {
                    z71 z71Var2 = gkaVar.b2;
                    if (!z71Var2.U) {
                        z71Var2.setLoading(true);
                        gkaVar.U0((TLRPC.User) gkaVar.U1, null, null);
                        break;
                    }
                }
                break;
            case 28:
                Runnable runnable = ((bla) obj).e;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                mma mmaVar = (mma) obj;
                il ilVar = mmaVar.x1.a;
                il ilVar2 = il.b;
                if (ilVar == ilVar2) {
                    ilVar2 = il.a;
                }
                mmaVar.A0(hl.j(0L, ilVar2), true, false, true);
                mmaVar.l1.setText("");
                break;
        }
    }
}
