// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.media.projection.MediaProjectionManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ up8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mk0 mk0Var;
        ml9 ml9Var;
        byte b = this.a;
        boolean z = false;
        Object[] objArr = 0;
        final byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                bh2 bh2Var = (bh2) view;
                int intValue = ((Integer) bh2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z2 = !zArr[intValue];
                zArr[intValue] = z2;
                bh2Var.c(z2, true);
                break;
            case 1:
                fq8 fq8Var = (fq8) obj;
                if (!fq8Var.a) {
                    if (fq8Var.y != 0 || !fq8Var.E) {
                        fq8Var.a(false, true);
                        break;
                    } else {
                        ((Activity) fq8Var.getContext()).startActivityForResult(((MediaProjectionManager) fq8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 2:
                ymc ymcVar = (ymc) obj;
                if (!ymcVar.a) {
                    if (ymcVar.x != 0) {
                        ymcVar.a(false, true);
                        break;
                    } else {
                        ((Activity) ymcVar.getContext()).startActivityForResult(((MediaProjectionManager) ymcVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 3:
                ((yx8) obj).dismiss();
                break;
            case 4:
                nz8 nz8Var = (nz8) obj;
                ProxyListActivity proxyListActivity = nz8Var.s;
                jha jhaVar = nz8Var.d;
                vz8 vz8Var = new vz8(null);
                vz8Var.e = new efa[3];
                vz8Var.f = new xnb[2];
                vz8Var.s = new q49[3];
                vz8Var.E = 1.0f;
                vz8Var.F = new float[2];
                vz8Var.G = true;
                vz8Var.M = new qz8(vz8Var, (byte) 0);
                vz8Var.K = jhaVar;
                proxyListActivity.presentFragment(vz8Var);
                break;
            case 5:
                ((g19) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                break;
            case 6:
                wd9 wd9Var = (wd9) obj;
                d51 d51Var = wd9Var.s;
                if (d51Var.e0 && !d51Var.R) {
                    d51Var.setLoading(true);
                    xd9 xd9Var = wd9Var.w;
                    CharSequence text = ((TextView) wd9Var.h.b).getText();
                    byte[] bArr = wd9Var.d.option;
                    String charSequence = wd9Var.n.getText().toString();
                    int i = xd9.v1;
                    xd9Var.L0(text, bArr, charSequence);
                    break;
                }
                break;
            case 7:
                td9 td9Var = (td9) ((jo0) obj).e;
                if (td9Var != null) {
                    td9Var.run();
                    break;
                }
                break;
            case 8:
                ((gf9) obj).performClick();
                break;
            case 9:
                ai9 ai9Var = (ai9) obj;
                gk9 gk9Var = ai9Var.h;
                if (gk9Var != null && (mk0Var = ai9Var.f) != null) {
                    xk9 xk9Var = gk9Var.a;
                    if (xk9.w3(mk0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mk0Var.b;
                        kj9 kj9Var = xk9Var.R3;
                        if (kj9Var != null) {
                            kj9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        xk9Var.g3.O(true);
                        kj9 kj9Var2 = xk9Var.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.h();
                            break;
                        }
                    }
                }
                break;
            case 10:
                ol9 ol9Var = (ol9) obj;
                mk0 mk0Var2 = ol9Var.a;
                if (mk0Var2 != null && (ml9Var = ol9Var.H) != null) {
                    ((tk9) ml9Var).a.p3.y(mk0Var2);
                    break;
                }
                break;
            case 11:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    rv9 rv9Var = saveToGallerySettingsActivity.c;
                    l.put(rv9Var.d, rv9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                break;
            case 12:
                ((ww9) obj).onBackPressed();
                break;
            case 13:
                ((f14) obj).f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            case 14:
                ((ve5) obj).dismiss();
                break;
            case 15:
                ky9 ky9Var = (ky9) ((ox0) obj).d;
                Activity activity = ky9Var.G;
                e eVar = ky9Var.H;
                int i2 = r61.m1;
                if (eVar != null && activity != null) {
                    final r61 r61Var = new r61(b2, activity, z);
                    r61Var.w0 = false;
                    r61Var.v0 = false;
                    int i3 = pqb.d6;
                    r61Var.L(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(pqb.f0(pqb.v0(pqb.i6, r61Var.J0), 1, -1));
                    nrb.s(imageView, pqb.Aj, r61Var.J0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(R.drawable.ic_layer_close);
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: ar3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b3 = objArr2;
                            r61 r61Var2 = r61Var;
                            switch (b3) {
                                case 0:
                                    r61Var2.dismiss();
                                    break;
                                default:
                                    r61Var2.dismiss();
                                    vq3 q = vq3.q(r61Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(ep7.e5, new Object[0]);
                                    q.getMessagesStorage().a.c(new rq3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    int M = gl.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, que.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    p5b p5bVar = new p5b(activity, r61Var.a);
                    p5bVar.setStickerNum(9);
                    p5bVar.getImageReceiver().M(1);
                    linearLayout.addView(p5bVar, que.t(ep7.u1, ep7.u1, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = pqb.j5;
                    nrb.X(textView, i4, null);
                    ks2.r(20.0f, 1, 2131751303, textView, null);
                    linearLayout.addView(textView, que.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    nrb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(sc6.a0("DownloadedFilesMessage", null, 2131751302, new Object[0]));
                    linearLayout.addView(textView2, que.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(gl.o());
                    textView3.setText(sc6.M0(2131748443, null));
                    nrb.X(textView3, pqb.Ji, null);
                    int M2 = gl.M(8.0f);
                    int i5 = pqb.Fi;
                    int w0 = pqb.w0(null, i5, false);
                    int o = en2.o(pqb.w0(null, i3, false), ep7.E1);
                    hf0 i0 = pqb.i0(M2, M2, M2, M2, w0, o, o);
                    jrb M3 = nrb.M(i5);
                    jrb g = nrb.g(i3, ep7.E1);
                    textView3.setBackground(i0);
                    nrb.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, que.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(gl.o());
                    textView4.setText(sc6.M0(2131752050, null));
                    nrb.X(textView4, i5, null);
                    int M4 = gl.M(8.0f);
                    int o2 = en2.o(pqb.w0(null, i5, false), ep7.E1);
                    hf0 i02 = pqb.i0(M4, M4, M4, M4, 0, o2, o2);
                    jrb g2 = nrb.g(i5, ep7.E1);
                    textView4.setBackground(i02);
                    nrb.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, que.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    r61Var.O = nestedScrollView;
                    textView3.setOnClickListener(new se3(r61Var, eVar, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: ar3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b3 = b2;
                            r61 r61Var2 = r61Var;
                            switch (b3) {
                                case 0:
                                    r61Var2.dismiss();
                                    break;
                                default:
                                    r61Var2.dismiss();
                                    vq3 q = vq3.q(r61Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(ep7.e5, new Object[0]);
                                    q.getMessagesStorage().a.c(new rq3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    r61Var.show();
                    break;
                }
                break;
            case 16:
                xs0 xs0Var = ((my9) obj).d;
                xs0Var.setText("");
                gl.F3(xs0Var);
                break;
            case 17:
                new an8(((zy9) obj).b, 24, true).show();
                break;
            case 18:
                ((zz9) obj).S(false);
                break;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                y57 y57Var = secretMediaViewer.g0;
                if (y57Var != null) {
                    TLRPC.Message message = y57Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        jh5 jh5Var = secretMediaViewer.r;
                        if (!jh5Var.W) {
                            secretMediaViewer.m();
                            break;
                        } else {
                            jh5Var.f(true);
                            break;
                        }
                    }
                }
                break;
            case 20:
                m4a m4aVar = (m4a) obj;
                if (m4aVar.V1 instanceof TLRPC.User) {
                    d51 d51Var2 = m4aVar.c2;
                    if (!d51Var2.R) {
                        d51Var2.setLoading(true);
                        m4aVar.Z0((TLRPC.User) m4aVar.V1, null, null);
                        break;
                    }
                }
                break;
            case 21:
                Runnable runnable = ((h5a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 22:
                s6a s6aVar = (s6a) obj;
                oj ojVar = s6aVar.y1.a;
                oj ojVar2 = oj.b;
                if (ojVar == ojVar2) {
                    ojVar2 = oj.a;
                }
                s6aVar.F0(nj.j(0L, ojVar2), true, false, true);
                s6aVar.m1.setText("");
                break;
            case 23:
                SessionsActivity sessionsActivity = ((lda) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                        na1.h0(sessionsActivity.getParentActivity(), 2, new jda(sessionsActivity));
                        break;
                    } else {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        break;
                    }
                }
                break;
            case 24:
                fha fhaVar = (fha) ((hw3) obj).w;
                ArrayList arrayList = fhaVar.s;
                if (!arrayList.isEmpty()) {
                    fhaVar.r = TextUtils.join(" ", arrayList).toString();
                    fhaVar.n = false;
                    fhaVar.d();
                    fhaVar.x = null;
                    if (fhaVar.b != 0) {
                        fhaVar.b = (byte) 0;
                        eha ehaVar = fhaVar.I;
                        if (ehaVar != null) {
                            ((gh3) ehaVar).g(0);
                            break;
                        }
                    }
                }
                break;
            case 25:
                e eVar2 = ((eka) obj).f.y1;
                if (eVar2 != null && eVar2.getParentLayout() != null) {
                    ((ActionBarLayout) eVar2.getParentLayout()).p();
                    break;
                }
                break;
            case 26:
                ((jz9) obj).run();
                break;
            case 27:
                wla wlaVar = (wla) obj;
                if (wlaVar.d != null) {
                    int intValue2 = ((Integer) view.getTag()).intValue();
                    ula ulaVar = wlaVar.d;
                    int i6 = wlaVar.c[intValue2];
                    y57 y57Var2 = wlaVar.b[intValue2];
                    vh4 vh4Var = ((th4) ((t05) ulaVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = vh4.t0;
                    vh4Var.e(i6, wlaVar, y57Var2, intValue2);
                    break;
                }
                break;
            case 28:
                yna ynaVar = (yna) obj;
                if (!ynaVar.y.f) {
                    if (!ynaVar.x.f) {
                        if (ynaVar.c == xna.b) {
                            gl.B3(4.0f, ynaVar, null);
                            break;
                        }
                    } else {
                        vna vnaVar = ynaVar.a;
                        boolean z3 = ynaVar.b;
                        d6 d6Var = vnaVar.f0;
                        if (d6Var != null) {
                            d6Var.b(z3 ? 1 : 0);
                            break;
                        }
                    }
                }
                break;
            default:
                ((sta) obj).dismiss();
                break;
        }
    }
}
