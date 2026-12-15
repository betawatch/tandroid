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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i09 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public i09(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, vd] */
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
        oqa oqaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                zy8 zy8Var = profileActivity.O;
                if (zy8Var == null || (oqaVar = zy8Var.L0) == null || !oqaVar.p0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.Q3();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.c3(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                tw2 tw2Var = new tw2(bundle, profileActivity.A0);
                tw2Var.P = new wy8(profileActivity, X1);
                profileActivity.presentFragment(tw2Var);
                return;
            }
            if (i == 3) {
                Bundle j2 = jo4.j(3, "onlySelect", "dialogsType", true);
                j2.putString("selectAlertString", ki6.M0(2131745264, null));
                j2.putString("selectAlertStringGroup", ki6.M0(2131745265, null));
                om3 om3Var = new om3(j2);
                om3Var.E2 = profileActivity;
                profileActivity.presentFragment(om3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new tw2(bundle2, profileActivity.A0));
                return;
            }
            byte b2 = 15;
            if (i == 5) {
                TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X12 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                String M0 = ki6.M0(2131751511, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131754088, null);
                alertDialog$Builder.j(ki6.M0(2131751557, null), new se8(this, X12, b2));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                profileActivity.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    izb.X(textView, gyb.k7, profileActivity.A0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.W2(false);
                return;
            }
            if (i == 45) {
                profileActivity.W2(true);
                return;
            }
            final byte b3 = 0;
            byte b4 = 24;
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new ut8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                cyb cybVar = profileActivity.A0;
                il8 il8Var = new il8(this, b4);
                Pattern pattern = dk.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    vy0 g = ss9.g(1, null, context, false);
                    iy0 iy0Var = g.w0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    jb9 jb9Var = new jb9(context);
                    linearLayout.addView(jb9Var, l3f.t(uv7.u1, uv7.u1, 17, 0, 21, 0, 11));
                    jb9Var.f(R.raw.raised_hand, uv7.u1, uv7.u1, null);
                    jb9Var.setAutoRepeat(false);
                    jb9Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(bm.o());
                    textView2.setGravity(17);
                    textView2.setText(ki6.M0(2131751381, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = gyb.A6;
                    izb.X(textView2, i12, cybVar);
                    linearLayout.addView(textView2, l3f.t(-1, -2, 17, 20, 0, 20, 14));
                    vt8 vt8Var = new vt8(context, cybVar);
                    vt8Var.a.l(ki6.M0(2131751380, null), false);
                    vt8Var.b.setText(ki6.M0(2131751377, null));
                    vt8Var.d.setVisibility(8);
                    ImageView imageView = vt8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    izb.s(imageView, i12, cybVar, mode);
                    linearLayout.addView(vt8Var, l3f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    vt8 vt8Var2 = new vt8(context, cybVar);
                    vt8Var2.a.l(ki6.M0(2131751379, null), false);
                    vt8Var2.b.setText(ki6.M0(2131751376, null));
                    vt8Var2.d.setVisibility(8);
                    ImageView imageView2 = vt8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    izb.s(imageView2, i12, cybVar, mode);
                    linearLayout.addView(vt8Var2, l3f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    vt8 vt8Var3 = new vt8(context, cybVar);
                    vt8Var3.a.l(ki6.M0(2131751378, null), false);
                    vt8Var3.b.setText(ki6.M0(2131751375, null));
                    vt8Var3.d.setVisibility(8);
                    ImageView imageView3 = vt8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    izb.s(imageView3, i12, cybVar, mode);
                    linearLayout.addView(vt8Var3, l3f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    o61 o61Var = new o61(cybVar, context, true);
                    o61Var.setOnClickListener(new t(zArr, iy0Var, (byte) 16));
                    o61Var.f();
                    o61Var.i(ki6.M0(2131751382, null), false, true);
                    linearLayout.addView(o61Var, l3f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    g.N = linearLayout;
                    g.show();
                    g.n(new ch2(zArr, il8Var, (byte) 24));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().s5(profileActivity.e1, 0, false, new zq2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = ki6.J0(1, "DeleteTopics");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic f = oj7.s1(i10).j4.f(profileActivity.f1, profileActivity.g1);
                deVar2.U = ki6.a0("DeleteSelectedTopic", null, 2131751457, f == null ? "topic" : f.title);
                alertDialog$Builder2.j(ki6.M0(2131751557, null), new vd(this) { // from class: g09
                    public final /* synthetic */ i09 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // vd
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void o(de deVar3, int i13) {
                        ir5 ir5Var;
                        ir5 ir5Var2;
                        ir5 ir5Var3;
                        ir5 ir5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        wi7 wi7Var;
                        TLRPC.Photo photo;
                        byte b5 = b3;
                        i09 i09Var = this.b;
                        switch (b5) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = i09Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                profileActivity2.getMessagesController().j4.d(arrayList, profileActivity2.f1);
                                profileActivity2.J1 = (byte) 0;
                                ir5Var = ((e) profileActivity2).parentLayout;
                                if (ir5Var != null) {
                                    ir5Var2 = ((e) profileActivity2).parentLayout;
                                    if (ir5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < ir5Var3.getFragmentStack().size(); i16++) {
                                            ir5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) ir5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof gw1) && ((gw1) eVar).c() == profileActivity2.g1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new m41(x21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, ki6.J0(1, "TopicsDeleted")).j();
                                }
                                deVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = i09Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (oj7.s1(i14).x2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.j1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = i09Var.b;
                                int realPosition = profileActivity4.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.w2;
                                if (profileActivity4.J2 == null || realPosition != 0) {
                                    if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().p2(userFull, true);
                                        profileActivity4.p4(false);
                                    }
                                    if (profileActivity4.o0.getRealCount() == 1) {
                                        profileActivity4.E3(true);
                                    }
                                    if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize x = xf4.x(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize x2 = xf4.x(F2.sizes, 1000, false, null, false);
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
                                        cm7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new hk7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                    }
                                    lz8 lz8Var = profileActivity4.o0;
                                    ArrayList arrayList2 = lz8Var.Y0;
                                    ArrayList arrayList3 = lz8Var.W0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (wi7Var = lz8Var.T0) == null) {
                                            arrayList3.remove(realPosition);
                                            lz8Var.V0.remove(realPosition);
                                            lz8Var.U0.remove(realPosition);
                                            lz8Var.X0.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            lz8Var.Z0.remove(realPosition);
                                            lz8Var.a1.remove(realPosition);
                                            lz8Var.b1.remove(realPosition);
                                            lz8Var.e1.delete(realPosition);
                                            lz8Var.c1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                lz8Var.Q0 = (vt5) arrayList2.get(0);
                                                lz8Var.R0 = null;
                                                lz8Var.S0 = null;
                                            }
                                            lz8Var.E0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            wi7Var.e(photo2.id);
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
                                            profileActivity4.a.B0(0, m.getTop() - profileActivity4.o2(), f73.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.r0.a();
                                    if (profileActivity4.H6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.H6, true);
                                    }
                                    profileActivity4.p2 = (bm.R1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || bm.D1()) ? false : true;
                                    profileActivity4.J2 = null;
                                    profileActivity4.K2 = null;
                                    lz8 lz8Var2 = profileActivity4.o0;
                                    lz8Var2.I0 = true;
                                    lz8Var2.L0 = profileActivity4.L2;
                                    lz8Var2.r1 = null;
                                    lz8Var2.s1 = null;
                                    lz8Var2.setCreateThumbFromParent(false);
                                    profileActivity4.p4(true);
                                    profileActivity4.N3(false, true);
                                    uv7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = oj7.w5;
                                    notificationCenter.k(2, Integer.valueOf(oj7.w5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(ki6.M0(2131752564, null), new ld8((byte) 11));
                deVar2.show();
                TextView textView3 = (TextView) deVar2.d(-1);
                if (textView3 != null) {
                    izb.X(textView3, gyb.k7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                rk9.A0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.q1) {
                    profileActivity.presentFragment(j8c.g0(profileActivity.f1, profileActivity.g1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j3 = profileActivity.f1;
                if (j3 != 0) {
                    bundle3.putLong("chat_id", j3);
                } else if (profileActivity.s2) {
                    bundle3.putLong("user_id", profileActivity.e1);
                }
                fb2 fb2Var = new fb2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    fb2Var.r0(chatFull);
                } else {
                    fb2Var.s0(profileActivity.w2);
                }
                profileActivity.presentFragment(fb2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X13 != null) {
                    Bundle j4 = jo4.j(2, "onlySelect", "dialogsType", true);
                    j4.putBoolean("resetDelegate", false);
                    j4.putBoolean("closeFragment", false);
                    om3 om3Var2 = new om3(j4);
                    om3Var2.E2 = new hd8((Object) this, (Object) X13, (Object) om3Var2, (byte) 3);
                    profileActivity.presentFragment(om3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.h3();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.E2 != null) {
                        j = si3.E(r0.id);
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
                    sy6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = sy6.U1;
                    mediaDataController.z0(j, 0, null);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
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
                        ji2 ji2Var = new ji2(bundle4);
                        ji2Var.C0(profileActivity.v2);
                        profileActivity.presentFragment(ji2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.k3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(vbb.f0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.n3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.e3();
                        return;
                    }
                    if (i == 48) {
                        x4d x4dVar = new x4d(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)));
                        x4dVar.g0 = true;
                        profileActivity.presentFragment(x4dVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle j6 = g37.j(2, TeXSymbolParser.TYPE_ATTR);
                        j6.putLong("dialog_id", -profileActivity.f1);
                        zs6 zs6Var = new zs6(j6, null);
                        zs6Var.c = profileActivity.v2;
                        profileActivity.presentFragment(zs6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M02 = ki6.M0(2131754063, null);
                        de deVar3 = alertDialog$Builder3.a;
                        deVar3.S = M02;
                        deVar3.U = ki6.M0(2131754064, null);
                        alertDialog$Builder3.j(ki6.M0(2131744475, null), new vd(this) { // from class: g09
                            public final /* synthetic */ i09 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // vd
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void o(de deVar32, int i13) {
                                ir5 ir5Var;
                                ir5 ir5Var2;
                                ir5 ir5Var3;
                                ir5 ir5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                wi7 wi7Var;
                                TLRPC.Photo photo;
                                byte b5 = b;
                                i09 i09Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = i09Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                        profileActivity2.getMessagesController().j4.d(arrayList, profileActivity2.f1);
                                        profileActivity2.J1 = (byte) 0;
                                        ir5Var = ((e) profileActivity2).parentLayout;
                                        if (ir5Var != null) {
                                            ir5Var2 = ((e) profileActivity2).parentLayout;
                                            if (ir5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < ir5Var3.getFragmentStack().size(); i16++) {
                                                    ir5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) ir5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof gw1) && ((gw1) eVar).c() == profileActivity2.g1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new m41(x21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, ki6.J0(1, "TopicsDeleted")).j();
                                        }
                                        deVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = i09Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (oj7.s1(i14).x2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.j1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = i09Var.b;
                                        int realPosition = profileActivity4.o0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.w2;
                                        if (profileActivity4.J2 == null || realPosition != 0) {
                                            if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().p2(userFull, true);
                                                profileActivity4.p4(false);
                                            }
                                            if (profileActivity4.o0.getRealCount() == 1) {
                                                profileActivity4.E3(true);
                                            }
                                            if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize x = xf4.x(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize x2 = xf4.x(F2.sizes, 1000, false, null, false);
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
                                                cm7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new hk7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                            }
                                            lz8 lz8Var = profileActivity4.o0;
                                            ArrayList arrayList2 = lz8Var.Y0;
                                            ArrayList arrayList3 = lz8Var.W0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (wi7Var = lz8Var.T0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    lz8Var.V0.remove(realPosition);
                                                    lz8Var.U0.remove(realPosition);
                                                    lz8Var.X0.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    lz8Var.Z0.remove(realPosition);
                                                    lz8Var.a1.remove(realPosition);
                                                    lz8Var.b1.remove(realPosition);
                                                    lz8Var.e1.delete(realPosition);
                                                    lz8Var.c1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        lz8Var.Q0 = (vt5) arrayList2.get(0);
                                                        lz8Var.R0 = null;
                                                        lz8Var.S0 = null;
                                                    }
                                                    lz8Var.E0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    wi7Var.e(photo2.id);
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
                                                    profileActivity4.a.B0(0, m.getTop() - profileActivity4.o2(), f73.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.r0.a();
                                            if (profileActivity4.H6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.H6, true);
                                            }
                                            profileActivity4.p2 = (bm.R1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || bm.D1()) ? false : true;
                                            profileActivity4.J2 = null;
                                            profileActivity4.K2 = null;
                                            lz8 lz8Var2 = profileActivity4.o0;
                                            lz8Var2.I0 = true;
                                            lz8Var2.L0 = profileActivity4.L2;
                                            lz8Var2.r1 = null;
                                            lz8Var2.s1 = null;
                                            lz8Var2.setCreateThumbFromParent(false);
                                            profileActivity4.p4(true);
                                            profileActivity4.N3(false, true);
                                            uv7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = oj7.w5;
                                            notificationCenter.k(2, Integer.valueOf(oj7.w5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(ki6.M0(2131752564, null), null);
                        profileActivity.showDialog(deVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        fv0.l(i9, profileActivity.e1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || o21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            lz8 lz8Var = profileActivity.o0;
                            vt5 D = lz8Var.D(lz8Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                xf4.H(i8);
                                File L = xf4.L(D.f, z ? "mp4" : null, true, true);
                                if (z && !L.exists()) {
                                    L = new File(xf4.A(0), xf4.s("mp4", D.f));
                                }
                                if (L.exists()) {
                                    MediaController.b0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new va((byte) 5, this, z));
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
                        ad8 ad8Var = new ad8();
                        ad8Var.I = profileActivity;
                        profileActivity.presentFragment(ad8Var);
                        return;
                    }
                    if (i == 42) {
                        if (bm.g(profileActivity.getMessagesController().P2 + "/" + wlc.p(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))))) {
                            m41.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new ig1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new ro6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (oj7.s1(i3).x2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.o0.getRealPosition();
                            vt5 D2 = profileActivity.o0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                xf4.H(i4);
                                Drawable[] drawableArr = PhotoViewer.f9;
                                File L2 = xf4.L(D2.f, PhotoViewer.o0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    vt5 G = profileActivity.o0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    xf4.H(i5);
                                    str = xf4.L(G == null ? null : G.f, PhotoViewer.o0(G), true, true).getAbsolutePath();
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
                                profileActivity.j3();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        lz8 lz8Var2 = profileActivity.o0;
                        vt5 D3 = lz8Var2.D(lz8Var2.getRealPosition());
                        if (D3 != null) {
                            byte b5 = D3.p;
                            de deVar4 = alertDialog$Builder4.a;
                            if (b5 == 2) {
                                r6 = 0;
                                deVar4.S = ki6.M0(2131754068, null);
                                deVar4.U = ki6.M0(2131754070, null);
                            } else {
                                r6 = 0;
                                deVar4.S = ki6.M0(2131754079, null);
                                deVar4.U = ki6.M0(2131754081, null);
                            }
                            final byte b6 = 2;
                            alertDialog$Builder4.j(ki6.M0(2131751557, r6), new vd(this) { // from class: g09
                                public final /* synthetic */ i09 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // vd
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void o(de deVar32, int i13) {
                                    ir5 ir5Var;
                                    ir5 ir5Var2;
                                    ir5 ir5Var3;
                                    ir5 ir5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    wi7 wi7Var;
                                    TLRPC.Photo photo;
                                    byte b52 = b6;
                                    i09 i09Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = i09Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                            profileActivity2.getMessagesController().j4.d(arrayList, profileActivity2.f1);
                                            profileActivity2.J1 = (byte) 0;
                                            ir5Var = ((e) profileActivity2).parentLayout;
                                            if (ir5Var != null) {
                                                ir5Var2 = ((e) profileActivity2).parentLayout;
                                                if (ir5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < ir5Var3.getFragmentStack().size(); i16++) {
                                                        ir5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) ir5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof gw1) && ((gw1) eVar).c() == profileActivity2.g1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new m41(x21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, ki6.J0(1, "TopicsDeleted")).j();
                                            }
                                            deVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = i09Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (oj7.s1(i14).x2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.j1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = i09Var.b;
                                            int realPosition2 = profileActivity4.o0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.o0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.w2;
                                            if (profileActivity4.J2 == null || realPosition2 != 0) {
                                                if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().p2(userFull, true);
                                                    profileActivity4.p4(false);
                                                }
                                                if (profileActivity4.o0.getRealCount() == 1) {
                                                    profileActivity4.E3(true);
                                                }
                                                if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize x = xf4.x(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize x2 = xf4.x(F2.sizes, 1000, false, null, false);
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
                                                    cm7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new hk7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                                }
                                                lz8 lz8Var3 = profileActivity4.o0;
                                                ArrayList arrayList2 = lz8Var3.Y0;
                                                ArrayList arrayList3 = lz8Var3.W0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (wi7Var = lz8Var3.T0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        lz8Var3.V0.remove(realPosition2);
                                                        lz8Var3.U0.remove(realPosition2);
                                                        lz8Var3.X0.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        lz8Var3.Z0.remove(realPosition2);
                                                        lz8Var3.a1.remove(realPosition2);
                                                        lz8Var3.b1.remove(realPosition2);
                                                        lz8Var3.e1.delete(realPosition2);
                                                        lz8Var3.c1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            lz8Var3.Q0 = (vt5) arrayList2.get(0);
                                                            lz8Var3.R0 = null;
                                                            lz8Var3.S0 = null;
                                                        }
                                                        lz8Var3.E0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        wi7Var.e(photo2.id);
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
                                                        profileActivity4.a.B0(0, m.getTop() - profileActivity4.o2(), f73.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.r0.a();
                                                if (profileActivity4.H6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.H6, true);
                                                }
                                                profileActivity4.p2 = (bm.R1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || bm.D1()) ? false : true;
                                                profileActivity4.J2 = null;
                                                profileActivity4.K2 = null;
                                                lz8 lz8Var22 = profileActivity4.o0;
                                                lz8Var22.I0 = true;
                                                lz8Var22.L0 = profileActivity4.L2;
                                                lz8Var22.r1 = null;
                                                lz8Var22.s1 = null;
                                                lz8Var22.setCreateThumbFromParent(false);
                                                profileActivity4.p4(true);
                                                profileActivity4.N3(false, true);
                                                uv7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = oj7.w5;
                                                notificationCenter.k(2, Integer.valueOf(oj7.w5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(ki6.M0(2131752564, r6), r6);
                            profileActivity.showDialog(deVar4);
                            TextView textView4 = (TextView) deVar4.d(-1);
                            if (textView4 != null) {
                                izb.X(textView4, gyb.k7, profileActivity.A0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.o0.getRealPosition();
                    TLRPC.Photo F = profileActivity.o0.F(realPosition2);
                    if (F != null) {
                        lz8 lz8Var3 = profileActivity.o0;
                        ArrayList arrayList = lz8Var3.c1;
                        ArrayList arrayList2 = lz8Var3.b1;
                        ArrayList arrayList3 = lz8Var3.a1;
                        ArrayList arrayList4 = lz8Var3.Z0;
                        ArrayList arrayList5 = lz8Var3.X0;
                        ArrayList arrayList6 = lz8Var3.V0;
                        ArrayList arrayList7 = lz8Var3.Y0;
                        ArrayList arrayList8 = lz8Var3.W0;
                        wi7 wi7Var = lz8Var3.T0;
                        if (wi7Var != null) {
                            wi7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            lz8Var3.d1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = lz8Var3.U0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            vt5 vt5Var = (vt5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, vt5Var);
                            vt5 vt5Var2 = (vt5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, vt5Var2);
                            vt5 vt5Var3 = (vt5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, vt5Var3);
                            vnc vncVar = (vnc) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, vncVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f2 = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f2);
                            lz8Var3.Q0 = (vt5) arrayList7.get(0);
                        }
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        ilc userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new kw8(this, userConfig, F, (byte) 5));
                        profileActivity.M.m(profileActivity.e1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize x = xf4.x(F.sizes, 800, false, null, false);
                        if (X14 != null) {
                            TLRPC.PhotoSize x2 = xf4.x(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = X14.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = x2.location;
                            userProfilePhoto.photo_big = x.location;
                            userConfig.v(X14);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            uv7.f(i7).k(uv7.l0, new Object[0]);
                            profileActivity.p4(true);
                        }
                        lz8 lz8Var4 = profileActivity.o0;
                        lz8Var4.E0.g();
                        lz8Var4.L();
                        return;
                    }
                    return;
                }
            } else {
                i2 = 16;
            }
            profileActivity.d3(i == i2);
        }
    }
}
