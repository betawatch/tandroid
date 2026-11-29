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
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uo8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rfc rfcVar;
        ml0 ml0Var;
        wl9 wl9Var;
        byte b = this.a;
        boolean z = false;
        final byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                wo8 wo8Var = ((vo8) obj).y;
                if (wo8Var.r && (rfcVar = wo8Var.f) != null) {
                    rfcVar.a(5);
                    break;
                }
                break;
            case 1:
                PrivacyControlActivity privacyControlActivity = ((zp8) obj).d;
                privacyControlActivity.showDialog(new jn8((e) privacyControlActivity, 27, false));
                break;
            case 2:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                ai2 ai2Var = (ai2) view;
                int intValue = ((Integer) ai2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z2 = !zArr[intValue];
                zArr[intValue] = z2;
                ai2Var.c(z2, true);
                break;
            case 3:
                mq8 mq8Var = (mq8) obj;
                if (!mq8Var.a) {
                    if (mq8Var.y != 0 || !mq8Var.E) {
                        mq8Var.a(false, true);
                        break;
                    } else {
                        ((Activity) mq8Var.getContext()).startActivityForResult(((MediaProjectionManager) mq8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 4:
                jnc jncVar = (jnc) obj;
                if (!jncVar.a) {
                    if (jncVar.x != 0) {
                        jncVar.a(false, true);
                        break;
                    } else {
                        ((Activity) jncVar.getContext()).startActivityForResult(((MediaProjectionManager) jncVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 5:
                ((hy8) obj).dismiss();
                break;
            case 6:
                wz8 wz8Var = (wz8) obj;
                ProxyListActivity proxyListActivity = wz8Var.s;
                qha qhaVar = wz8Var.d;
                d09 d09Var = new d09(null);
                d09Var.e = new kfa[3];
                d09Var.f = new job[2];
                d09Var.s = new x49[3];
                d09Var.E = 1.0f;
                d09Var.F = new float[2];
                d09Var.G = true;
                d09Var.M = new zz8(d09Var, (byte) 0);
                d09Var.K = qhaVar;
                proxyListActivity.presentFragment(d09Var);
                break;
            case 7:
                ((o19) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                break;
            case 8:
                ge9 ge9Var = (ge9) obj;
                c61 c61Var = ge9Var.s;
                if (c61Var.e0 && !c61Var.R) {
                    c61Var.setLoading(true);
                    he9 he9Var = ge9Var.w;
                    CharSequence text = ((TextView) ge9Var.h.b).getText();
                    byte[] bArr = ge9Var.d.option;
                    String charSequence = ge9Var.n.getText().toString();
                    int i = he9.v1;
                    he9Var.L0(text, bArr, charSequence);
                    break;
                }
                break;
            case 9:
                ee9 ee9Var = (ee9) ((jp0) obj).e;
                if (ee9Var != null) {
                    ee9Var.run();
                    break;
                }
                break;
            case 10:
                ((qf9) obj).performClick();
                break;
            case 11:
                ((kh9) obj).dismiss();
                break;
            case 12:
                ji9 ji9Var = (ji9) obj;
                qk9 qk9Var = ji9Var.h;
                if (qk9Var != null && (ml0Var = ji9Var.f) != null) {
                    hl9 hl9Var = qk9Var.a;
                    if (hl9.v3(ml0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) ml0Var.b;
                        uj9 uj9Var = hl9Var.R3;
                        if (uj9Var != null) {
                            uj9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        hl9Var.g3.O(true);
                        uj9 uj9Var2 = hl9Var.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.h();
                            break;
                        }
                    }
                }
                break;
            case 13:
                yl9 yl9Var = (yl9) obj;
                ml0 ml0Var2 = yl9Var.a;
                if (ml0Var2 != null && (wl9Var = yl9Var.H) != null) {
                    ((dl9) wl9Var).a.p3.y(ml0Var2);
                    break;
                }
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    bw9 bw9Var = saveToGallerySettingsActivity.c;
                    l.put(bw9Var.d, bw9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                break;
            case 15:
                ((ex9) obj).onBackPressed();
                break;
            case 16:
                ((b24) obj).f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            case 17:
                ((qf5) obj).dismiss();
                break;
            case 18:
                sy9 sy9Var = (sy9) ((ny0) obj).d;
                Activity activity = sy9Var.G;
                e eVar = sy9Var.H;
                int i2 = q71.m1;
                if (eVar != null && activity != null) {
                    final q71 q71Var = new q71(b2, activity, z);
                    q71Var.w0 = false;
                    q71Var.v0 = false;
                    int i3 = brb.d6;
                    q71Var.L(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(brb.f0(brb.v0(brb.i6, q71Var.J0), 1, -1));
                    asb.s(imageView, brb.Aj, q71Var.J0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(R.drawable.ic_layer_close);
                    final Object[] objArr = null == true ? 1 : 0;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: xr3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b3 = objArr;
                            q71 q71Var2 = q71Var;
                            switch (b3) {
                                case 0:
                                    q71Var2.dismiss();
                                    break;
                                default:
                                    q71Var2.dismiss();
                                    sr3 q = sr3.q(q71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(op7.e5, new Object[0]);
                                    q.getMessagesStorage().a.c(new or3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    int L = hm.L(8.0f);
                    imageView.setPadding(L, L, L, L);
                    frameLayout.addView(imageView, dve.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    w5b w5bVar = new w5b(activity, q71Var.a);
                    w5bVar.setStickerNum(9);
                    w5bVar.getImageReceiver().M(1);
                    linearLayout.addView(w5bVar, dve.t(op7.u1, op7.u1, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = brb.j5;
                    asb.X(textView, i4, null);
                    ht2.r(20.0f, 1, 2131751279, textView, null);
                    linearLayout.addView(textView, dve.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    asb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(nd6.a0("DownloadedFilesMessage", null, 2131751278, new Object[0]));
                    linearLayout.addView(textView2, dve.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(hm.o());
                    textView3.setText(nd6.M0(2131748419, null));
                    asb.X(textView3, brb.Ji, null);
                    int L2 = hm.L(8.0f);
                    int i5 = brb.Fi;
                    int w0 = brb.w0(null, i5, false);
                    int p = co2.p(brb.w0(null, i3, false), op7.E1);
                    hg0 i0 = brb.i0(L2, L2, L2, L2, w0, p, p);
                    wrb M = asb.M(i5);
                    wrb g = asb.g(i3, op7.E1);
                    textView3.setBackground(i0);
                    asb.j(textView3, i0, M, g, null);
                    linearLayout.addView(textView3, dve.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(hm.o());
                    textView4.setText(nd6.M0(2131752026, null));
                    asb.X(textView4, i5, null);
                    int L3 = hm.L(8.0f);
                    int p2 = co2.p(brb.w0(null, i5, false), op7.E1);
                    hg0 i02 = brb.i0(L3, L3, L3, L3, 0, p2, p2);
                    wrb g2 = asb.g(i5, op7.E1);
                    textView4.setBackground(i02);
                    asb.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, dve.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    q71Var.O = nestedScrollView;
                    textView3.setOnClickListener(new sf3(q71Var, eVar, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: xr3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b3 = b2;
                            q71 q71Var2 = q71Var;
                            switch (b3) {
                                case 0:
                                    q71Var2.dismiss();
                                    break;
                                default:
                                    q71Var2.dismiss();
                                    sr3 q = sr3.q(q71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(op7.e5, new Object[0]);
                                    q.getMessagesStorage().a.c(new or3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    q71Var.show();
                    break;
                }
                break;
            case 19:
                wc wcVar = ((uy9) obj).d;
                wcVar.setText("");
                hm.E3(wcVar);
                break;
            case 20:
                new jn8(((iz9) obj).b, 24, true).show();
                break;
            case 21:
                ((h0a) obj).S(false);
                break;
            case 22:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                s67 s67Var = secretMediaViewer.g0;
                if (s67Var != null) {
                    TLRPC.Message message = s67Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        ei5 ei5Var = secretMediaViewer.r;
                        if (!ei5Var.W) {
                            secretMediaViewer.m();
                            break;
                        } else {
                            ei5Var.f(true);
                            break;
                        }
                    }
                }
                break;
            case 23:
                u4a u4aVar = (u4a) obj;
                if (u4aVar.V1 instanceof TLRPC.User) {
                    c61 c61Var2 = u4aVar.c2;
                    if (!c61Var2.R) {
                        c61Var2.setLoading(true);
                        u4aVar.Z0((TLRPC.User) u4aVar.V1, null, null);
                        break;
                    }
                }
                break;
            case 24:
                Runnable runnable = ((o5a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 25:
                z6a z6aVar = (z6a) obj;
                pk pkVar = z6aVar.y1.a;
                pk pkVar2 = pk.b;
                if (pkVar == pkVar2) {
                    pkVar2 = pk.a;
                }
                z6aVar.F0(ok.j(0L, pkVar2), true, false, true);
                z6aVar.m1.setText("");
                break;
            case 26:
                SessionsActivity sessionsActivity = ((rda) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                        nb1.j0(sessionsActivity.getParentActivity(), 2, new pda(sessionsActivity));
                        break;
                    } else {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        break;
                    }
                }
                break;
            case 27:
                mha mhaVar = (mha) ((ex3) obj).w;
                ArrayList arrayList = mhaVar.s;
                if (!arrayList.isEmpty()) {
                    mhaVar.r = TextUtils.join(" ", arrayList).toString();
                    mhaVar.n = false;
                    mhaVar.d();
                    mhaVar.x = null;
                    if (mhaVar.b != 0) {
                        mhaVar.b = (byte) 0;
                        lha lhaVar = mhaVar.I;
                        if (lhaVar != null) {
                            ((gi3) lhaVar).e(0);
                            break;
                        }
                    }
                }
                break;
            case 28:
                e eVar2 = ((lka) obj).f.y1;
                if (eVar2 != null && eVar2.getParentLayout() != null) {
                    ((ActionBarLayout) eVar2.getParentLayout()).p();
                    break;
                }
                break;
            default:
                ((xy9) obj).run();
                break;
        }
    }
}
