// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cy8 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public cy8(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, td] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // d6
    public final void b(int i) {
        long j;
        int i2;
        ?? r6;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        loa loaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                vw8 vw8Var = profileActivity.O;
                if (vw8Var == null || (loaVar = vw8Var.L0) == null || !loaVar.o0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.P3();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.b3(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                dw2 dw2Var = new dw2(bundle, profileActivity.A0);
                dw2Var.P = new sw8(profileActivity, X1);
                profileActivity.presentFragment(dw2Var);
                return;
            }
            if (i == 3) {
                Bundle j2 = xg4.j(3, "onlySelect", "dialogsType", true);
                j2.putString("selectAlertString", fg6.M0(2131745303, null));
                j2.putString("selectAlertStringGroup", fg6.M0(2131745304, null));
                xl3 xl3Var = new xl3(j2);
                xl3Var.E2 = profileActivity;
                profileActivity.presentFragment(xl3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new dw2(bundle2, profileActivity.A0));
                return;
            }
            if (i == 5) {
                TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X12 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                String M0 = fg6.M0(2131751510, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131754088, null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new bf8((Object) this, (Object) X12, (byte) 13));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                profileActivity.showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, profileActivity.A0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.V2(false);
                return;
            }
            if (i == 45) {
                profileActivity.V2(true);
                return;
            }
            byte b2 = 18;
            final byte b3 = 0;
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new tr8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                nvb nvbVar = profileActivity.A0;
                dk8 dk8Var = new dk8(this, b2);
                Pattern pattern = xj.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    qy0 h = to9.h(1, null, context, false);
                    dy0 dy0Var = h.w0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    g99 g99Var = new g99(context);
                    linearLayout.addView(g99Var, n0f.t(yt7.u1, yt7.u1, 17, 0, 21, 0, 11));
                    g99Var.f(R.raw.raised_hand, yt7.u1, yt7.u1, null);
                    g99Var.setAutoRepeat(false);
                    g99Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(ul.o());
                    textView2.setGravity(17);
                    textView2.setText(fg6.M0(2131751380, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = svb.G6;
                    qwb.X(textView2, i12, nvbVar);
                    linearLayout.addView(textView2, n0f.t(-1, -2, 17, 20, 0, 20, 14));
                    ur8 ur8Var = new ur8(context, nvbVar);
                    ur8Var.a.l(fg6.M0(2131751379, null), false);
                    ur8Var.b.setText(fg6.M0(2131751376, null));
                    ur8Var.d.setVisibility(8);
                    ImageView imageView = ur8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    qwb.s(imageView, i12, nvbVar, mode);
                    linearLayout.addView(ur8Var, n0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    ur8 ur8Var2 = new ur8(context, nvbVar);
                    ur8Var2.a.l(fg6.M0(2131751378, null), false);
                    ur8Var2.b.setText(fg6.M0(2131751375, null));
                    ur8Var2.d.setVisibility(8);
                    ImageView imageView2 = ur8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    qwb.s(imageView2, i12, nvbVar, mode);
                    linearLayout.addView(ur8Var2, n0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    ur8 ur8Var3 = new ur8(context, nvbVar);
                    ur8Var3.a.l(fg6.M0(2131751377, null), false);
                    ur8Var3.b.setText(fg6.M0(2131751374, null));
                    ur8Var3.d.setVisibility(8);
                    ImageView imageView3 = ur8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    qwb.s(imageView3, i12, nvbVar, mode);
                    linearLayout.addView(ur8Var3, n0f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    g61 g61Var = new g61(nvbVar, context, true);
                    g61Var.setOnClickListener(new t(zArr, dy0Var, (byte) 16));
                    g61Var.f();
                    g61Var.i(fg6.M0(2131751381, null), false, true);
                    linearLayout.addView(g61Var, n0f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.N = linearLayout;
                    h.show();
                    h.n(new qg2(zArr, dk8Var, (byte) 23));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().s5(profileActivity.e1, 0, false, new jq2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = fg6.J0(1, "DeleteTopics");
                wd wdVar2 = alertDialog$Builder2.a;
                wdVar2.S = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic f = qh7.s1(i10).j4.f(profileActivity.f1, profileActivity.g1);
                wdVar2.U = fg6.a0("DeleteSelectedTopic", null, 2131751456, f == null ? "topic" : f.title);
                alertDialog$Builder2.j(fg6.M0(2131751556, null), new td(this) { // from class: ay8
                    public final /* synthetic */ cy8 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // td
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void r(wd wdVar3, int i13) {
                        fp5 fp5Var;
                        fp5 fp5Var2;
                        fp5 fp5Var3;
                        fp5 fp5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        zg7 zg7Var;
                        TLRPC.Photo photo;
                        byte b4 = b3;
                        cy8 cy8Var = this.b;
                        switch (b4) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = cy8Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                profileActivity2.getMessagesController().j4.d(arrayList, profileActivity2.f1);
                                profileActivity2.J1 = (byte) 0;
                                fp5Var = ((e) profileActivity2).parentLayout;
                                if (fp5Var != null) {
                                    fp5Var2 = ((e) profileActivity2).parentLayout;
                                    if (fp5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < fp5Var3.getFragmentStack().size(); i16++) {
                                            fp5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) fp5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof gw1) && ((gw1) eVar).c() == profileActivity2.g1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new h41(s21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, fg6.J0(1, "TopicsDeleted")).j();
                                }
                                wdVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = cy8Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (qh7.s1(i14).x2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.j1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = cy8Var.b;
                                int realPosition = profileActivity4.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.w2;
                                if (profileActivity4.J2 == null || realPosition != 0) {
                                    if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().m2(userFull, true);
                                        profileActivity4.o4(false);
                                    }
                                    if (profileActivity4.o0.getRealCount() == 1) {
                                        profileActivity4.D3(true);
                                    }
                                    if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize x = df4.x(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize x2 = df4.x(F2.sizes, 1000, false, null, false);
                                            if (x != null && x2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                        }
                                        profileActivity4.getMessagesController().j0(null);
                                    } else {
                                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                        tL_inputPhoto.id = F.id;
                                        tL_inputPhoto.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        tL_inputPhoto.file_reference = bArr;
                                        if (bArr == null) {
                                            tL_inputPhoto.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                        gk7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new xi7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                    }
                                    hx8 hx8Var = profileActivity4.o0;
                                    ArrayList arrayList2 = hx8Var.Y0;
                                    ArrayList arrayList3 = hx8Var.W0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (zg7Var = hx8Var.T0) == null) {
                                            arrayList3.remove(realPosition);
                                            hx8Var.V0.remove(realPosition);
                                            hx8Var.U0.remove(realPosition);
                                            hx8Var.X0.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            hx8Var.Z0.remove(realPosition);
                                            hx8Var.a1.remove(realPosition);
                                            hx8Var.b1.remove(realPosition);
                                            hx8Var.e1.delete(realPosition);
                                            hx8Var.c1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                hx8Var.Q0 = (sr5) arrayList2.get(0);
                                                hx8Var.R0 = null;
                                                hx8Var.S0 = null;
                                            }
                                            hx8Var.E0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            zg7Var.e(photo2.id);
                                            z = true;
                                        }
                                    }
                                    if (z || profileActivity4.o0.getRealCount() <= 0) {
                                        profileActivity4.o0.setVisibility(8);
                                        profileActivity4.f0.setForegroundAlpha(1.0f);
                                        profileActivity4.Y.setVisibility(0);
                                        profileActivity4.I0 = true;
                                        View m = profileActivity4.c.m(0);
                                        if (m != null) {
                                            profileActivity4.a.A0(0, m.getTop() - profileActivity4.n2(), n63.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.r0.a();
                                    if (profileActivity4.H6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.H6, true);
                                    }
                                    profileActivity4.p2 = (ul.Q1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || ul.C1()) ? false : true;
                                    profileActivity4.J2 = null;
                                    profileActivity4.K2 = null;
                                    hx8 hx8Var2 = profileActivity4.o0;
                                    hx8Var2.I0 = true;
                                    hx8Var2.L0 = profileActivity4.L2;
                                    hx8Var2.r1 = null;
                                    hx8Var2.s1 = null;
                                    hx8Var2.setCreateThumbFromParent(false);
                                    profileActivity4.o4(true);
                                    profileActivity4.M3(false, true);
                                    yt7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = qh7.w5;
                                    notificationCenter.k(2, Integer.valueOf(qh7.w5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(fg6.M0(2131752563, null), new hb8((byte) 10));
                wdVar2.show();
                TextView textView3 = (TextView) wdVar2.f(-1);
                if (textView3 != null) {
                    qwb.X(textView3, svb.q7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                oi9.A0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.q1) {
                    profileActivity.presentFragment(r5c.f0(profileActivity.f1, profileActivity.g1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j3 = profileActivity.f1;
                if (j3 != 0) {
                    bundle3.putLong("chat_id", j3);
                } else if (profileActivity.s2) {
                    bundle3.putLong("user_id", profileActivity.e1);
                }
                za2 za2Var = new za2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    za2Var.q0(chatFull);
                } else {
                    za2Var.r0(profileActivity.w2);
                }
                profileActivity.presentFragment(za2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X13 != null) {
                    Bundle j4 = xg4.j(2, "onlySelect", "dialogsType", true);
                    j4.putBoolean("resetDelegate", false);
                    j4.putBoolean("closeFragment", false);
                    xl3 xl3Var2 = new xl3(j4);
                    xl3Var2.E2 = new db8((Object) this, (Object) X13, (Object) xl3Var2, (byte) 3);
                    profileActivity.presentFragment(xl3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.g3();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.E2 != null) {
                        j = ai3.E(r0.id);
                    } else {
                        j = profileActivity.e1;
                        if (j == 0) {
                            long j5 = profileActivity.f1;
                            if (j5 == 0) {
                                return;
                            } else {
                                j = -j5;
                            }
                        }
                    }
                    yw6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = yw6.U1;
                    mediaDataController.z0(j, 0, null);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            }
            if (i != 15) {
                i2 = 16;
                if (i != 16) {
                    if (i == 17) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("chat_id", profileActivity.f1);
                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle4.putBoolean("open_search", true);
                        wh2 wh2Var = new wh2(bundle4);
                        wh2Var.B0(profileActivity.v2);
                        profileActivity.presentFragment(wh2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.j3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(l9b.e0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.m3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.d3();
                        return;
                    }
                    if (i == 48) {
                        e2d e2dVar = new e2d(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)));
                        e2dVar.g0 = true;
                        profileActivity.presentFragment(e2dVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle j6 = ez6.j(2, TeXSymbolParser.TYPE_ATTR);
                        j6.putLong("dialog_id", -profileActivity.f1);
                        vq6 vq6Var = new vq6(j6, null);
                        vq6Var.c = profileActivity.v2;
                        profileActivity.presentFragment(vq6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M02 = fg6.M0(2131754063, null);
                        wd wdVar3 = alertDialog$Builder3.a;
                        wdVar3.S = M02;
                        wdVar3.U = fg6.M0(2131754064, null);
                        alertDialog$Builder3.j(fg6.M0(2131744514, null), new td(this) { // from class: ay8
                            public final /* synthetic */ cy8 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // td
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void r(wd wdVar32, int i13) {
                                fp5 fp5Var;
                                fp5 fp5Var2;
                                fp5 fp5Var3;
                                fp5 fp5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                zg7 zg7Var;
                                TLRPC.Photo photo;
                                byte b4 = b;
                                cy8 cy8Var = this.b;
                                switch (b4) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = cy8Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                        profileActivity2.getMessagesController().j4.d(arrayList, profileActivity2.f1);
                                        profileActivity2.J1 = (byte) 0;
                                        fp5Var = ((e) profileActivity2).parentLayout;
                                        if (fp5Var != null) {
                                            fp5Var2 = ((e) profileActivity2).parentLayout;
                                            if (fp5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < fp5Var3.getFragmentStack().size(); i16++) {
                                                    fp5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) fp5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof gw1) && ((gw1) eVar).c() == profileActivity2.g1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new h41(s21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, fg6.J0(1, "TopicsDeleted")).j();
                                        }
                                        wdVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = cy8Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (qh7.s1(i14).x2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.j1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = cy8Var.b;
                                        int realPosition = profileActivity4.o0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.w2;
                                        if (profileActivity4.J2 == null || realPosition != 0) {
                                            if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().m2(userFull, true);
                                                profileActivity4.o4(false);
                                            }
                                            if (profileActivity4.o0.getRealCount() == 1) {
                                                profileActivity4.D3(true);
                                            }
                                            if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize x = df4.x(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize x2 = df4.x(F2.sizes, 1000, false, null, false);
                                                    if (x != null && x2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                                    }
                                                } else {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                }
                                                profileActivity4.getMessagesController().j0(null);
                                            } else {
                                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                tL_inputPhoto.id = F.id;
                                                tL_inputPhoto.access_hash = F.access_hash;
                                                byte[] bArr = F.file_reference;
                                                tL_inputPhoto.file_reference = bArr;
                                                if (bArr == null) {
                                                    tL_inputPhoto.file_reference = new byte[0];
                                                }
                                                profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                                gk7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new xi7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                            }
                                            hx8 hx8Var = profileActivity4.o0;
                                            ArrayList arrayList2 = hx8Var.Y0;
                                            ArrayList arrayList3 = hx8Var.W0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (zg7Var = hx8Var.T0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    hx8Var.V0.remove(realPosition);
                                                    hx8Var.U0.remove(realPosition);
                                                    hx8Var.X0.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    hx8Var.Z0.remove(realPosition);
                                                    hx8Var.a1.remove(realPosition);
                                                    hx8Var.b1.remove(realPosition);
                                                    hx8Var.e1.delete(realPosition);
                                                    hx8Var.c1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        hx8Var.Q0 = (sr5) arrayList2.get(0);
                                                        hx8Var.R0 = null;
                                                        hx8Var.S0 = null;
                                                    }
                                                    hx8Var.E0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    zg7Var.e(photo2.id);
                                                    z = true;
                                                }
                                            }
                                            if (z || profileActivity4.o0.getRealCount() <= 0) {
                                                profileActivity4.o0.setVisibility(8);
                                                profileActivity4.f0.setForegroundAlpha(1.0f);
                                                profileActivity4.Y.setVisibility(0);
                                                profileActivity4.I0 = true;
                                                View m = profileActivity4.c.m(0);
                                                if (m != null) {
                                                    profileActivity4.a.A0(0, m.getTop() - profileActivity4.n2(), n63.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.r0.a();
                                            if (profileActivity4.H6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.H6, true);
                                            }
                                            profileActivity4.p2 = (ul.Q1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || ul.C1()) ? false : true;
                                            profileActivity4.J2 = null;
                                            profileActivity4.K2 = null;
                                            hx8 hx8Var2 = profileActivity4.o0;
                                            hx8Var2.I0 = true;
                                            hx8Var2.L0 = profileActivity4.L2;
                                            hx8Var2.r1 = null;
                                            hx8Var2.s1 = null;
                                            hx8Var2.setCreateThumbFromParent(false);
                                            profileActivity4.o4(true);
                                            profileActivity4.M3(false, true);
                                            yt7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = qh7.w5;
                                            notificationCenter.k(2, Integer.valueOf(qh7.w5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
                        profileActivity.showDialog(wdVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        av0.l(i9, profileActivity.e1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || j21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            hx8 hx8Var = profileActivity.o0;
                            sr5 D = hx8Var.D(hx8Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                df4.H(i8);
                                File L = df4.L(D.f, z ? "mp4" : null, true, true);
                                if (z && !L.exists()) {
                                    L = new File(df4.A(0), df4.s("mp4", D.f));
                                }
                                if (L.exists()) {
                                    MediaController.g0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new ua((byte) 5, this, z));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i == 30) {
                        profileActivity.presentFragment(new UserInfoActivity());
                        return;
                    }
                    if (i == 40) {
                        wa8 wa8Var = new wa8();
                        wa8Var.I = profileActivity;
                        profileActivity.presentFragment(wa8Var);
                        return;
                    }
                    if (i == 42) {
                        if (ul.g(profileActivity.getMessagesController().P2 + "/" + ijc.p(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))))) {
                            h41.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new cg1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new lm6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (qh7.s1(i3).x2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.o0.getRealPosition();
                            sr5 D2 = profileActivity.o0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                df4.H(i4);
                                Drawable[] drawableArr = PhotoViewer.e9;
                                File L2 = df4.L(D2.f, PhotoViewer.o0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    sr5 G = profileActivity.o0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    df4.H(i5);
                                    str = df4.L(G == null ? null : G.f, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.r0.p(L2.getAbsolutePath(), str, r9);
                                return;
                            }
                            return;
                        }
                        if (i != 35) {
                            if (i == 36) {
                                profileActivity.i3();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        hx8 hx8Var2 = profileActivity.o0;
                        sr5 D3 = hx8Var2.D(hx8Var2.getRealPosition());
                        if (D3 != null) {
                            byte b4 = D3.p;
                            wd wdVar4 = alertDialog$Builder4.a;
                            if (b4 == 2) {
                                r6 = 0;
                                wdVar4.S = fg6.M0(2131754068, null);
                                wdVar4.U = fg6.M0(2131754070, null);
                            } else {
                                r6 = 0;
                                wdVar4.S = fg6.M0(2131754079, null);
                                wdVar4.U = fg6.M0(2131754081, null);
                            }
                            final byte b5 = 2;
                            alertDialog$Builder4.j(fg6.M0(2131751556, r6), new td(this) { // from class: ay8
                                public final /* synthetic */ cy8 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // td
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void r(wd wdVar32, int i13) {
                                    fp5 fp5Var;
                                    fp5 fp5Var2;
                                    fp5 fp5Var3;
                                    fp5 fp5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    zg7 zg7Var;
                                    TLRPC.Photo photo;
                                    byte b42 = b5;
                                    cy8 cy8Var = this.b;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = cy8Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                            profileActivity2.getMessagesController().j4.d(arrayList, profileActivity2.f1);
                                            profileActivity2.J1 = (byte) 0;
                                            fp5Var = ((e) profileActivity2).parentLayout;
                                            if (fp5Var != null) {
                                                fp5Var2 = ((e) profileActivity2).parentLayout;
                                                if (fp5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < fp5Var3.getFragmentStack().size(); i16++) {
                                                        fp5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) fp5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof gw1) && ((gw1) eVar).c() == profileActivity2.g1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new h41(s21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, fg6.J0(1, "TopicsDeleted")).j();
                                            }
                                            wdVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = cy8Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (qh7.s1(i14).x2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.j1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = cy8Var.b;
                                            int realPosition2 = profileActivity4.o0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.o0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.w2;
                                            if (profileActivity4.J2 == null || realPosition2 != 0) {
                                                if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().m2(userFull, true);
                                                    profileActivity4.o4(false);
                                                }
                                                if (profileActivity4.o0.getRealCount() == 1) {
                                                    profileActivity4.D3(true);
                                                }
                                                if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize x = df4.x(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize x2 = df4.x(F2.sizes, 1000, false, null, false);
                                                        if (x != null && x2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                                        }
                                                    } else {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                    }
                                                    profileActivity4.getMessagesController().j0(null);
                                                } else {
                                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                    tL_inputPhoto.id = F.id;
                                                    tL_inputPhoto.access_hash = F.access_hash;
                                                    byte[] bArr = F.file_reference;
                                                    tL_inputPhoto.file_reference = bArr;
                                                    if (bArr == null) {
                                                        tL_inputPhoto.file_reference = new byte[0];
                                                    }
                                                    profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                                    gk7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new xi7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                                }
                                                hx8 hx8Var3 = profileActivity4.o0;
                                                ArrayList arrayList2 = hx8Var3.Y0;
                                                ArrayList arrayList3 = hx8Var3.W0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (zg7Var = hx8Var3.T0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        hx8Var3.V0.remove(realPosition2);
                                                        hx8Var3.U0.remove(realPosition2);
                                                        hx8Var3.X0.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        hx8Var3.Z0.remove(realPosition2);
                                                        hx8Var3.a1.remove(realPosition2);
                                                        hx8Var3.b1.remove(realPosition2);
                                                        hx8Var3.e1.delete(realPosition2);
                                                        hx8Var3.c1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            hx8Var3.Q0 = (sr5) arrayList2.get(0);
                                                            hx8Var3.R0 = null;
                                                            hx8Var3.S0 = null;
                                                        }
                                                        hx8Var3.E0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        zg7Var.e(photo2.id);
                                                        z2 = true;
                                                    }
                                                }
                                                if (z2 || profileActivity4.o0.getRealCount() <= 0) {
                                                    profileActivity4.o0.setVisibility(8);
                                                    profileActivity4.f0.setForegroundAlpha(1.0f);
                                                    profileActivity4.Y.setVisibility(0);
                                                    profileActivity4.I0 = true;
                                                    View m = profileActivity4.c.m(0);
                                                    if (m != null) {
                                                        profileActivity4.a.A0(0, m.getTop() - profileActivity4.n2(), n63.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.r0.a();
                                                if (profileActivity4.H6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.H6, true);
                                                }
                                                profileActivity4.p2 = (ul.Q1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || ul.C1()) ? false : true;
                                                profileActivity4.J2 = null;
                                                profileActivity4.K2 = null;
                                                hx8 hx8Var22 = profileActivity4.o0;
                                                hx8Var22.I0 = true;
                                                hx8Var22.L0 = profileActivity4.L2;
                                                hx8Var22.r1 = null;
                                                hx8Var22.s1 = null;
                                                hx8Var22.setCreateThumbFromParent(false);
                                                profileActivity4.o4(true);
                                                profileActivity4.M3(false, true);
                                                yt7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = qh7.w5;
                                                notificationCenter.k(2, Integer.valueOf(qh7.w5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(fg6.M0(2131752563, r6), r6);
                            profileActivity.showDialog(wdVar4);
                            TextView textView4 = (TextView) wdVar4.f(-1);
                            if (textView4 != null) {
                                qwb.X(textView4, svb.q7, profileActivity.A0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.o0.getRealPosition();
                    TLRPC.Photo F = profileActivity.o0.F(realPosition2);
                    if (F != null) {
                        hx8 hx8Var3 = profileActivity.o0;
                        ArrayList arrayList = hx8Var3.c1;
                        ArrayList arrayList2 = hx8Var3.b1;
                        ArrayList arrayList3 = hx8Var3.a1;
                        ArrayList arrayList4 = hx8Var3.Z0;
                        ArrayList arrayList5 = hx8Var3.X0;
                        ArrayList arrayList6 = hx8Var3.V0;
                        ArrayList arrayList7 = hx8Var3.Y0;
                        ArrayList arrayList8 = hx8Var3.W0;
                        zg7 zg7Var = hx8Var3.T0;
                        if (zg7Var != null) {
                            zg7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            hx8Var3.d1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = hx8Var3.U0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            sr5 sr5Var = (sr5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, sr5Var);
                            sr5 sr5Var2 = (sr5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, sr5Var2);
                            sr5 sr5Var3 = (sr5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, sr5Var3);
                            flc flcVar = (flc) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, flcVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f2 = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f2);
                            hx8Var3.Q0 = (sr5) arrayList7.get(0);
                        }
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        uic userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ju8(this, userConfig, F, (byte) 5));
                        profileActivity.M.m(profileActivity.e1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize x = df4.x(F.sizes, 800, false, null, false);
                        if (X14 != null) {
                            TLRPC.PhotoSize x2 = df4.x(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = X14.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = x2.location;
                            userProfilePhoto.photo_big = x.location;
                            userConfig.v(X14);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            yt7.f(i7).k(yt7.l0, new Object[0]);
                            profileActivity.o4(true);
                        }
                        hx8 hx8Var4 = profileActivity.o0;
                        hx8Var4.E0.g();
                        hx8Var4.L();
                        return;
                    }
                    return;
                }
            } else {
                i2 = 16;
            }
            profileActivity.c3(i == i2);
        }
    }
}
