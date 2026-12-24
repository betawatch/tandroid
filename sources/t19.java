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
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t19 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public t19(ProfileActivity profileActivity, Context context) {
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
        hsa hsaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                o09 o09Var = profileActivity.O;
                if (o09Var == null || (hsaVar = o09Var.w0) == null || !hsaVar.p0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.S3();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.e3(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                TLRPC.User Z1 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", Z1.id);
                bundle.putBoolean("addContact", true);
                qw2 qw2Var = new qw2(bundle, profileActivity.A0);
                qw2Var.P = new k09(profileActivity, Z1);
                profileActivity.presentFragment(qw2Var);
                return;
            }
            if (i == 3) {
                Bundle j2 = ho4.j(3, "onlySelect", "dialogsType", true);
                j2.putString("selectAlertString", wi6.M0(2131745214, null));
                j2.putString("selectAlertStringGroup", wi6.M0(2131745215, null));
                om3 om3Var = new om3(j2);
                om3Var.E2 = profileActivity;
                profileActivity.presentFragment(om3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new qw2(bundle2, profileActivity.A0));
                return;
            }
            byte b2 = 16;
            if (i == 5) {
                TLRPC.User Z12 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                if (Z12 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                String M0 = wi6.M0(2131751508, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131754088, null);
                alertDialog$Builder.j(wi6.M0(2131751554, null), new if8(this, Z12, b2));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                profileActivity.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, profileActivity.A0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.Y2(false);
                return;
            }
            if (i == 45) {
                profileActivity.Y2(true);
                return;
            }
            byte b3 = 8;
            byte b4 = 22;
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new lv8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                k0c k0cVar = profileActivity.A0;
                zm8 zm8Var = new zm8(this, b4);
                Pattern pattern = dk.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    ry0 g = nu9.g(1, null, context, false);
                    ey0 ey0Var = g.w0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    fd9 fd9Var = new fd9(context);
                    linearLayout.addView(fd9Var, n6f.t(xw7.u1, xw7.u1, 17, 0, 21, 0, 11));
                    fd9Var.f(R.raw.raised_hand, xw7.u1, xw7.u1, null);
                    fd9Var.setAutoRepeat(false);
                    fd9Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(bm.o());
                    textView2.setGravity(17);
                    textView2.setText(wi6.M0(2131751378, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = p0c.A6;
                    r1c.X(textView2, i12, k0cVar);
                    linearLayout.addView(textView2, n6f.t(-1, -2, 17, 20, 0, 20, 14));
                    mv8 mv8Var = new mv8(context, k0cVar);
                    mv8Var.a.l(wi6.M0(2131751377, null), false);
                    mv8Var.b.setText(wi6.M0(2131751374, null));
                    mv8Var.d.setVisibility(8);
                    ImageView imageView = mv8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    r1c.s(imageView, i12, k0cVar, mode);
                    linearLayout.addView(mv8Var, n6f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    mv8 mv8Var2 = new mv8(context, k0cVar);
                    mv8Var2.a.l(wi6.M0(2131751376, null), false);
                    mv8Var2.b.setText(wi6.M0(2131751373, null));
                    mv8Var2.d.setVisibility(8);
                    ImageView imageView2 = mv8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    r1c.s(imageView2, i12, k0cVar, mode);
                    linearLayout.addView(mv8Var2, n6f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    mv8 mv8Var3 = new mv8(context, k0cVar);
                    mv8Var3.a.l(wi6.M0(2131751375, null), false);
                    mv8Var3.b.setText(wi6.M0(2131751372, null));
                    mv8Var3.d.setVisibility(8);
                    ImageView imageView3 = mv8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    r1c.s(imageView3, i12, k0cVar, mode);
                    linearLayout.addView(mv8Var3, n6f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    l61 l61Var = new l61(k0cVar, context, true);
                    l61Var.setOnClickListener(new t(zArr, ey0Var, (byte) 16));
                    l61Var.f();
                    l61Var.i(wi6.M0(2131751379, null), false, true);
                    linearLayout.addView(l61Var, n6f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    g.N = linearLayout;
                    g.show();
                    g.n(new ch2(zArr, zm8Var, (byte) 24));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().u5(profileActivity.e1, 0, false, new xq2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = wi6.J0(1, "DeleteTopics");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic g2 = pk7.u1(i10).j4.g(profileActivity.f1, profileActivity.g1);
                final byte b5 = 0;
                deVar2.U = wi6.a0("DeleteSelectedTopic", null, 2131751454, g2 == null ? "topic" : g2.title);
                alertDialog$Builder2.j(wi6.M0(2131751554, null), new vd(this) { // from class: r19
                    public final /* synthetic */ t19 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // vd
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void u(de deVar3, int i13) {
                        tr5 tr5Var;
                        tr5 tr5Var2;
                        tr5 tr5Var3;
                        tr5 tr5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        yj7 yj7Var;
                        TLRPC.Photo photo;
                        byte b6 = b5;
                        t19 t19Var = this.b;
                        switch (b6) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = t19Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                profileActivity2.getMessagesController().j4.e(arrayList, profileActivity2.f1);
                                profileActivity2.J1 = (byte) 0;
                                tr5Var = ((e) profileActivity2).parentLayout;
                                if (tr5Var != null) {
                                    tr5Var2 = ((e) profileActivity2).parentLayout;
                                    if (tr5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < tr5Var3.getFragmentStack().size(); i16++) {
                                            tr5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) tr5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof zv1) && ((zv1) eVar).c() == profileActivity2.g1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new j41(u21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, wi6.J0(1, "TopicsDeleted")).j();
                                }
                                deVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = t19Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (pk7.u1(i14).y2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.j1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().Z1(Long.valueOf(profileActivity3.e1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = t19Var.b;
                                int realPosition = profileActivity4.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.w2;
                                if (profileActivity4.J2 == null || realPosition != 0) {
                                    if (profileActivity4.w5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().p2(userFull, true);
                                        profileActivity4.r4(false);
                                    }
                                    if (profileActivity4.o0.getRealCount() == 1) {
                                        profileActivity4.G3(true);
                                    }
                                    if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize y = uf4.y(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize y2 = uf4.y(F2.sizes, 1000, false, null, false);
                                            if (y != null && y2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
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
                                        en7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new il7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                    }
                                    a19 a19Var = profileActivity4.o0;
                                    ArrayList arrayList2 = a19Var.Y0;
                                    ArrayList arrayList3 = a19Var.W0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (yj7Var = a19Var.T0) == null) {
                                            arrayList3.remove(realPosition);
                                            a19Var.V0.remove(realPosition);
                                            a19Var.U0.remove(realPosition);
                                            a19Var.X0.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            a19Var.Z0.remove(realPosition);
                                            a19Var.a1.remove(realPosition);
                                            a19Var.b1.remove(realPosition);
                                            a19Var.e1.delete(realPosition);
                                            a19Var.c1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                a19Var.Q0 = (gu5) arrayList2.get(0);
                                                a19Var.R0 = null;
                                                a19Var.S0 = null;
                                            }
                                            a19Var.E0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            yj7Var.e(photo2.id);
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
                                            profileActivity4.a.C0(0, m.getTop() - profileActivity4.j2(), a73.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.r0.a();
                                    if (profileActivity4.v6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.v6, true);
                                    }
                                    profileActivity4.p2 = (bm.S1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().D() || bm.E1()) ? false : true;
                                    profileActivity4.J2 = null;
                                    profileActivity4.K2 = null;
                                    a19 a19Var2 = profileActivity4.o0;
                                    a19Var2.I0 = true;
                                    a19Var2.L0 = profileActivity4.L2;
                                    a19Var2.r1 = null;
                                    a19Var2.s1 = null;
                                    a19Var2.setCreateThumbFromParent(false);
                                    profileActivity4.r4(true);
                                    profileActivity4.P3(false, true);
                                    xw7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = pk7.w5;
                                    notificationCenter.k(2, Integer.valueOf(pk7.w5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(wi6.M0(2131752564, null), new ze8((byte) 11));
                deVar2.show();
                TextView textView3 = (TextView) deVar2.d(-1);
                if (textView3 != null) {
                    r1c.X(textView3, p0c.k7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                mm9.B0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.q1) {
                    profileActivity.presentFragment(yac.f0(profileActivity.f1, profileActivity.g1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j3 = profileActivity.f1;
                if (j3 != 0) {
                    bundle3.putLong("chat_id", j3);
                } else if (profileActivity.s2) {
                    bundle3.putLong("user_id", profileActivity.e1);
                }
                eb2 eb2Var = new eb2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    eb2Var.r0(chatFull);
                } else {
                    eb2Var.s0(profileActivity.w2);
                }
                profileActivity.presentFragment(eb2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User Z13 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
                if (Z13 != null) {
                    Bundle j4 = ho4.j(2, "onlySelect", "dialogsType", true);
                    j4.putBoolean("resetDelegate", false);
                    j4.putBoolean("closeFragment", false);
                    om3 om3Var2 = new om3(j4);
                    om3Var2.E2 = new ve8((Object) this, (Object) Z13, (Object) om3Var2, (byte) 3);
                    profileActivity.presentFragment(om3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.j3();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.E2 != null) {
                        j = qi3.E(r0.id);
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
                    uz6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = uz6.U1;
                    mediaDataController.A0(j, 0, null);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
            if (i == 15) {
                i2 = 16;
            } else {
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
                        profileActivity.m3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(pdb.e0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.p3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.g3();
                        return;
                    }
                    if (i == 48) {
                        e8d e8dVar = new e8d(profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1)));
                        e8dVar.g0 = true;
                        profileActivity.presentFragment(e8dVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle j6 = j47.j(2, TeXSymbolParser.TYPE_ATTR);
                        j6.putLong("dialog_id", -profileActivity.f1);
                        bu6 bu6Var = new bu6(j6, null);
                        bu6Var.c = profileActivity.v2;
                        profileActivity.presentFragment(bu6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M02 = wi6.M0(2131754063, null);
                        de deVar3 = alertDialog$Builder3.a;
                        deVar3.S = M02;
                        deVar3.U = wi6.M0(2131754064, null);
                        alertDialog$Builder3.j(wi6.M0(2131744396, null), new vd(this) { // from class: r19
                            public final /* synthetic */ t19 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // vd
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void u(de deVar32, int i13) {
                                tr5 tr5Var;
                                tr5 tr5Var2;
                                tr5 tr5Var3;
                                tr5 tr5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                yj7 yj7Var;
                                TLRPC.Photo photo;
                                byte b6 = b;
                                t19 t19Var = this.b;
                                switch (b6) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = t19Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                        profileActivity2.getMessagesController().j4.e(arrayList, profileActivity2.f1);
                                        profileActivity2.J1 = (byte) 0;
                                        tr5Var = ((e) profileActivity2).parentLayout;
                                        if (tr5Var != null) {
                                            tr5Var2 = ((e) profileActivity2).parentLayout;
                                            if (tr5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < tr5Var3.getFragmentStack().size(); i16++) {
                                                    tr5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) tr5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof zv1) && ((zv1) eVar).c() == profileActivity2.g1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new j41(u21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, wi6.J0(1, "TopicsDeleted")).j();
                                        }
                                        deVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = t19Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (pk7.u1(i14).y2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.j1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().Z1(Long.valueOf(profileActivity3.e1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = t19Var.b;
                                        int realPosition = profileActivity4.o0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.w2;
                                        if (profileActivity4.J2 == null || realPosition != 0) {
                                            if (profileActivity4.w5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().p2(userFull, true);
                                                profileActivity4.r4(false);
                                            }
                                            if (profileActivity4.o0.getRealCount() == 1) {
                                                profileActivity4.G3(true);
                                            }
                                            if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize y = uf4.y(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize y2 = uf4.y(F2.sizes, 1000, false, null, false);
                                                    if (y != null && y2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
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
                                                en7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new il7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                            }
                                            a19 a19Var = profileActivity4.o0;
                                            ArrayList arrayList2 = a19Var.Y0;
                                            ArrayList arrayList3 = a19Var.W0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (yj7Var = a19Var.T0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    a19Var.V0.remove(realPosition);
                                                    a19Var.U0.remove(realPosition);
                                                    a19Var.X0.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    a19Var.Z0.remove(realPosition);
                                                    a19Var.a1.remove(realPosition);
                                                    a19Var.b1.remove(realPosition);
                                                    a19Var.e1.delete(realPosition);
                                                    a19Var.c1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        a19Var.Q0 = (gu5) arrayList2.get(0);
                                                        a19Var.R0 = null;
                                                        a19Var.S0 = null;
                                                    }
                                                    a19Var.E0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    yj7Var.e(photo2.id);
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
                                                    profileActivity4.a.C0(0, m.getTop() - profileActivity4.j2(), a73.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.r0.a();
                                            if (profileActivity4.v6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.v6, true);
                                            }
                                            profileActivity4.p2 = (bm.S1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().D() || bm.E1()) ? false : true;
                                            profileActivity4.J2 = null;
                                            profileActivity4.K2 = null;
                                            a19 a19Var2 = profileActivity4.o0;
                                            a19Var2.I0 = true;
                                            a19Var2.L0 = profileActivity4.L2;
                                            a19Var2.r1 = null;
                                            a19Var2.s1 = null;
                                            a19Var2.setCreateThumbFromParent(false);
                                            profileActivity4.r4(true);
                                            profileActivity4.P3(false, true);
                                            xw7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = pk7.w5;
                                            notificationCenter.k(2, Integer.valueOf(pk7.w5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
                        profileActivity.showDialog(deVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        bv0.l(i9, profileActivity.e1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || l21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            a19 a19Var = profileActivity.o0;
                            gu5 D = a19Var.D(a19Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                uf4.I(i8);
                                File M = uf4.M(D.f, z ? "mp4" : null, true, true);
                                if (z && !M.exists()) {
                                    M = new File(uf4.B(0), uf4.t("mp4", D.f));
                                }
                                if (M.exists()) {
                                    MediaController.b0(M.toString(), profileActivity.getParentActivity(), 0, null, null, new va((byte) 5, this, z));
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
                        oe8 oe8Var = new oe8();
                        oe8Var.I = profileActivity;
                        profileActivity.presentFragment(oe8Var);
                        return;
                    }
                    if (i == 42) {
                        if (bm.g(profileActivity.getMessagesController().P2 + "/" + moc.p(profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1))))) {
                            j41.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new fg1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new fp6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (pk7.u1(i3).y2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.o0.getRealPosition();
                            gu5 D2 = profileActivity.o0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                uf4.I(i4);
                                Drawable[] drawableArr = PhotoViewer.f9;
                                File M2 = uf4.M(D2.f, PhotoViewer.p0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    gu5 G = profileActivity.o0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    uf4.I(i5);
                                    str = uf4.M(G == null ? null : G.f, PhotoViewer.p0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.r0.p(M2.getAbsolutePath(), str, r9);
                                return;
                            }
                            return;
                        }
                        if (i != 35) {
                            if (i == 36) {
                                profileActivity.l3();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        a19 a19Var2 = profileActivity.o0;
                        gu5 D3 = a19Var2.D(a19Var2.getRealPosition());
                        if (D3 != null) {
                            byte b6 = D3.p;
                            de deVar4 = alertDialog$Builder4.a;
                            if (b6 == 2) {
                                r6 = 0;
                                deVar4.S = wi6.M0(2131754068, null);
                                deVar4.U = wi6.M0(2131754070, null);
                            } else {
                                r6 = 0;
                                deVar4.S = wi6.M0(2131754079, null);
                                deVar4.U = wi6.M0(2131754081, null);
                            }
                            final byte b7 = 2;
                            alertDialog$Builder4.j(wi6.M0(2131751554, r6), new vd(this) { // from class: r19
                                public final /* synthetic */ t19 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // vd
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void u(de deVar32, int i13) {
                                    tr5 tr5Var;
                                    tr5 tr5Var2;
                                    tr5 tr5Var3;
                                    tr5 tr5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    yj7 yj7Var;
                                    TLRPC.Photo photo;
                                    byte b62 = b7;
                                    t19 t19Var = this.b;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = t19Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                            profileActivity2.getMessagesController().j4.e(arrayList, profileActivity2.f1);
                                            profileActivity2.J1 = (byte) 0;
                                            tr5Var = ((e) profileActivity2).parentLayout;
                                            if (tr5Var != null) {
                                                tr5Var2 = ((e) profileActivity2).parentLayout;
                                                if (tr5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < tr5Var3.getFragmentStack().size(); i16++) {
                                                        tr5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) tr5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof zv1) && ((zv1) eVar).c() == profileActivity2.g1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new j41(u21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, wi6.J0(1, "TopicsDeleted")).j();
                                            }
                                            deVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = t19Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (pk7.u1(i14).y2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.j1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().Z1(Long.valueOf(profileActivity3.e1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = t19Var.b;
                                            int realPosition2 = profileActivity4.o0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.o0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.w2;
                                            if (profileActivity4.J2 == null || realPosition2 != 0) {
                                                if (profileActivity4.w5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().p2(userFull, true);
                                                    profileActivity4.r4(false);
                                                }
                                                if (profileActivity4.o0.getRealCount() == 1) {
                                                    profileActivity4.G3(true);
                                                }
                                                if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize y = uf4.y(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize y2 = uf4.y(F2.sizes, 1000, false, null, false);
                                                        if (y != null && y2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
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
                                                    en7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new il7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                                }
                                                a19 a19Var3 = profileActivity4.o0;
                                                ArrayList arrayList2 = a19Var3.Y0;
                                                ArrayList arrayList3 = a19Var3.W0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (yj7Var = a19Var3.T0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        a19Var3.V0.remove(realPosition2);
                                                        a19Var3.U0.remove(realPosition2);
                                                        a19Var3.X0.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        a19Var3.Z0.remove(realPosition2);
                                                        a19Var3.a1.remove(realPosition2);
                                                        a19Var3.b1.remove(realPosition2);
                                                        a19Var3.e1.delete(realPosition2);
                                                        a19Var3.c1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            a19Var3.Q0 = (gu5) arrayList2.get(0);
                                                            a19Var3.R0 = null;
                                                            a19Var3.S0 = null;
                                                        }
                                                        a19Var3.E0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        yj7Var.e(photo2.id);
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
                                                        profileActivity4.a.C0(0, m.getTop() - profileActivity4.j2(), a73.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.r0.a();
                                                if (profileActivity4.v6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.v6, true);
                                                }
                                                profileActivity4.p2 = (bm.S1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().D() || bm.E1()) ? false : true;
                                                profileActivity4.J2 = null;
                                                profileActivity4.K2 = null;
                                                a19 a19Var22 = profileActivity4.o0;
                                                a19Var22.I0 = true;
                                                a19Var22.L0 = profileActivity4.L2;
                                                a19Var22.r1 = null;
                                                a19Var22.s1 = null;
                                                a19Var22.setCreateThumbFromParent(false);
                                                profileActivity4.r4(true);
                                                profileActivity4.P3(false, true);
                                                xw7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = pk7.w5;
                                                notificationCenter.k(2, Integer.valueOf(pk7.w5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(wi6.M0(2131752564, r6), r6);
                            profileActivity.showDialog(deVar4);
                            TextView textView4 = (TextView) deVar4.d(-1);
                            if (textView4 != null) {
                                r1c.X(textView4, p0c.k7, profileActivity.A0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.o0.getRealPosition();
                    TLRPC.Photo F = profileActivity.o0.F(realPosition2);
                    if (F != null) {
                        a19 a19Var3 = profileActivity.o0;
                        ArrayList arrayList = a19Var3.c1;
                        ArrayList arrayList2 = a19Var3.b1;
                        ArrayList arrayList3 = a19Var3.a1;
                        ArrayList arrayList4 = a19Var3.Z0;
                        ArrayList arrayList5 = a19Var3.X0;
                        ArrayList arrayList6 = a19Var3.V0;
                        ArrayList arrayList7 = a19Var3.Y0;
                        ArrayList arrayList8 = a19Var3.W0;
                        yj7 yj7Var = a19Var3.T0;
                        if (yj7Var != null) {
                            yj7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            a19Var3.d1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = a19Var3.U0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            gu5 gu5Var = (gu5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, gu5Var);
                            gu5 gu5Var2 = (gu5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, gu5Var2);
                            gu5 gu5Var3 = (gu5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, gu5Var3);
                            vqc vqcVar = (vqc) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, vqcVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f);
                            a19Var3.Q0 = (gu5) arrayList7.get(0);
                        }
                        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tLMethod_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        znc userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new lc8(this, userConfig, F, b3));
                        profileActivity.M.m(profileActivity.e1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User Z14 = profileActivity.getMessagesController().Z1(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize y = uf4.y(F.sizes, 800, false, null, false);
                        if (Z14 != null) {
                            TLRPC.PhotoSize y2 = uf4.y(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = Z14.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = y2.location;
                            userProfilePhoto.photo_big = y.location;
                            userConfig.v(Z14);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            xw7.f(i7).k(xw7.l0, new Object[0]);
                            profileActivity.r4(true);
                        }
                        a19 a19Var4 = profileActivity.o0;
                        a19Var4.E0.g();
                        a19Var4.L();
                        return;
                    }
                    return;
                }
                i2 = 16;
            }
            profileActivity.f3(i == i2);
        }
    }
}
