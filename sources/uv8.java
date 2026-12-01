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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uv8 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public uv8(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [ed, java.lang.String] */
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
        bma bmaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                yv8 yv8Var = profileActivity.O;
                if (yv8Var == null || (bmaVar = yv8Var.L0) == null || !bmaVar.o0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.E3();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.Q2(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                fv2 fv2Var = new fv2(bundle, profileActivity.A0);
                fv2Var.P = new nu8(profileActivity, X1);
                profileActivity.presentFragment(fv2Var);
                return;
            }
            if (i == 3) {
                Bundle j2 = of4.j(3, "onlySelect", "dialogsType", true);
                j2.putString("selectAlertString", ve6.M0(2131745350, null));
                j2.putString("selectAlertStringGroup", ve6.M0(2131745351, null));
                yk3 yk3Var = new yk3(j2);
                yk3Var.E2 = profileActivity;
                profileActivity.presentFragment(yk3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new fv2(bundle2, profileActivity.A0));
                return;
            }
            if (i == 5) {
                TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X12 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                String M0 = ve6.M0(2131751509, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131754088, null);
                alertDialog$Builder.j(ve6.M0(2131751555, null), new vc8((Object) this, (Object) X12, (byte) 13));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                profileActivity.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, profileActivity.A0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.K2(false);
                return;
            }
            if (i == 45) {
                profileActivity.K2(true);
                return;
            }
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new np8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                ysb ysbVar = profileActivity.A0;
                dl8 dl8Var = new dl8(this, (byte) 11);
                Pattern pattern = ij.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    yx0 h = mm9.h(1, null, context, false);
                    lx0 lx0Var = h.w0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    u69 u69Var = new u69(context);
                    linearLayout.addView(u69Var, uxe.t(nr7.u1, nr7.u1, 17, 0, 21, 0, 11));
                    u69Var.f(R.raw.raised_hand, nr7.u1, nr7.u1, null);
                    u69Var.setAutoRepeat(false);
                    u69Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(gl.o());
                    textView2.setGravity(17);
                    textView2.setText(ve6.M0(2131751379, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = ctb.G6;
                    aub.X(textView2, i12, ysbVar);
                    linearLayout.addView(textView2, uxe.t(-1, -2, 17, 20, 0, 20, 14));
                    op8 op8Var = new op8(context, ysbVar);
                    op8Var.a.l(ve6.M0(2131751378, null), false);
                    op8Var.b.setText(ve6.M0(2131751375, null));
                    op8Var.d.setVisibility(8);
                    ImageView imageView = op8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    aub.s(imageView, i12, ysbVar, mode);
                    linearLayout.addView(op8Var, uxe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    op8 op8Var2 = new op8(context, ysbVar);
                    op8Var2.a.l(ve6.M0(2131751377, null), false);
                    op8Var2.b.setText(ve6.M0(2131751374, null));
                    op8Var2.d.setVisibility(8);
                    ImageView imageView2 = op8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    aub.s(imageView2, i12, ysbVar, mode);
                    linearLayout.addView(op8Var2, uxe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    op8 op8Var3 = new op8(context, ysbVar);
                    op8Var3.a.l(ve6.M0(2131751376, null), false);
                    op8Var3.b.setText(ve6.M0(2131751373, null));
                    op8Var3.d.setVisibility(8);
                    ImageView imageView3 = op8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    aub.s(imageView3, i12, ysbVar, mode);
                    linearLayout.addView(op8Var3, uxe.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    o51 o51Var = new o51(ysbVar, context, true);
                    o51Var.setOnClickListener(new t(zArr, lx0Var, (byte) 16));
                    o51Var.f();
                    o51Var.i(ve6.M0(2131751380, null), false, true);
                    linearLayout.addView(o51Var, uxe.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.N = linearLayout;
                    h.show();
                    h.n(new yf2(zArr, dl8Var, (byte) 23));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().r5(profileActivity.e1, 0, false, new rp2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = ve6.J0(1, "DeleteTopics");
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic f = fg7.s1(i10).h4.f(profileActivity.f1, profileActivity.g1);
                final byte b2 = 0;
                hdVar2.U = ve6.a0("DeleteSelectedTopic", null, 2131751455, f == null ? "topic" : f.title);
                alertDialog$Builder2.j(ve6.M0(2131751555, null), new ed(this) { // from class: sv8
                    public final /* synthetic */ uv8 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // ed
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void r(hd hdVar3, int i13) {
                        xn5 xn5Var;
                        xn5 xn5Var2;
                        xn5 xn5Var3;
                        xn5 xn5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        of7 of7Var;
                        TLRPC.Photo photo;
                        byte b3 = b2;
                        uv8 uv8Var = this.b;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = uv8Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                profileActivity2.J1 = (byte) 0;
                                xn5Var = ((e) profileActivity2).parentLayout;
                                if (xn5Var != null) {
                                    xn5Var2 = ((e) profileActivity2).parentLayout;
                                    if (xn5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < xn5Var3.getFragmentStack().size(); i16++) {
                                            xn5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) xn5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof ov1) && ((ov1) eVar).c() == profileActivity2.g1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new p31(a21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, ve6.J0(1, "TopicsDeleted")).j();
                                }
                                hdVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = uv8Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (fg7.s1(i14).x2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.j1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = uv8Var.b;
                                int realPosition = profileActivity4.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.w2;
                                if (profileActivity4.J2 == null || realPosition != 0) {
                                    if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().l2(userFull, true);
                                        profileActivity4.d4(false);
                                    }
                                    if (profileActivity4.o0.getRealCount() == 1) {
                                        profileActivity4.s3(true);
                                    }
                                    if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize x = vd4.x(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize x2 = vd4.x(F2.sizes, 1000, false, null, false);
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
                                        vi7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.c(new kh7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                    }
                                    bv8 bv8Var = profileActivity4.o0;
                                    ArrayList arrayList2 = bv8Var.Y0;
                                    ArrayList arrayList3 = bv8Var.W0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (of7Var = bv8Var.T0) == null) {
                                            arrayList3.remove(realPosition);
                                            bv8Var.V0.remove(realPosition);
                                            bv8Var.U0.remove(realPosition);
                                            bv8Var.X0.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            bv8Var.Z0.remove(realPosition);
                                            bv8Var.a1.remove(realPosition);
                                            bv8Var.b1.remove(realPosition);
                                            bv8Var.e1.delete(realPosition);
                                            bv8Var.c1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                bv8Var.Q0 = (jq5) arrayList2.get(0);
                                                bv8Var.R0 = null;
                                                bv8Var.S0 = null;
                                            }
                                            bv8Var.E0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            of7Var.e(photo2.id);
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
                                            profileActivity4.a.A0(0, m.getTop() - profileActivity4.c2(), q53.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.r0.a();
                                    if (profileActivity4.p6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                    }
                                    profileActivity4.p2 = (gl.P1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || gl.B1()) ? false : true;
                                    profileActivity4.J2 = null;
                                    profileActivity4.K2 = null;
                                    bv8 bv8Var2 = profileActivity4.o0;
                                    bv8Var2.I0 = true;
                                    bv8Var2.L0 = profileActivity4.L2;
                                    bv8Var2.r1 = null;
                                    bv8Var2.s1 = null;
                                    bv8Var2.setCreateThumbFromParent(false);
                                    profileActivity4.d4(true);
                                    profileActivity4.B3(false, true);
                                    nr7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = fg7.s5;
                                    notificationCenter.k(2, Integer.valueOf(fg7.s5));
                                    profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(ve6.M0(2131752562, null), new ze8((byte) 6));
                hdVar2.show();
                TextView textView3 = (TextView) hdVar2.c(-1);
                if (textView3 != null) {
                    aub.X(textView3, ctb.q7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                ig9.A0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.q1) {
                    profileActivity.presentFragment(b3c.e0(profileActivity.f1, profileActivity.g1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j3 = profileActivity.f1;
                if (j3 != 0) {
                    bundle3.putLong("chat_id", j3);
                } else if (profileActivity.s2) {
                    bundle3.putLong("user_id", profileActivity.e1);
                }
                ha2 ha2Var = new ha2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    ha2Var.p0(chatFull);
                } else {
                    ha2Var.q0(profileActivity.w2);
                }
                profileActivity.presentFragment(ha2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X13 != null) {
                    Bundle j4 = of4.j(2, "onlySelect", "dialogsType", true);
                    j4.putBoolean("resetDelegate", false);
                    j4.putBoolean("closeFragment", false);
                    yk3 yk3Var2 = new yk3(j4);
                    yk3Var2.E2 = new x88((Object) this, (Object) X13, (Object) yk3Var2, (byte) 3);
                    profileActivity.presentFragment(yk3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.V2();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.E2 != null) {
                        j = bh3.E(r0.id);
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
                    ov6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = ov6.U1;
                    mediaDataController.z0(j, 0, null);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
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
                        eh2 eh2Var = new eh2(bundle4);
                        eh2Var.A0(profileActivity.v2);
                        profileActivity.presentFragment(eh2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.Y2();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(v6b.d0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.b3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.S2();
                        return;
                    }
                    if (i == 48) {
                        nzc nzcVar = new nzc(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)));
                        nzcVar.g0 = true;
                        profileActivity.presentFragment(nzcVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle j6 = sw6.j(2, TeXSymbolParser.TYPE_ATTR);
                        j6.putLong("dialog_id", -profileActivity.f1);
                        kp6 kp6Var = new kp6(j6, null);
                        kp6Var.c = profileActivity.v2;
                        profileActivity.presentFragment(kp6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M02 = ve6.M0(2131754063, null);
                        hd hdVar3 = alertDialog$Builder3.a;
                        hdVar3.S = M02;
                        hdVar3.U = ve6.M0(2131754064, null);
                        alertDialog$Builder3.j(ve6.M0(2131744564, null), new ed(this) { // from class: sv8
                            public final /* synthetic */ uv8 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // ed
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void r(hd hdVar32, int i13) {
                                xn5 xn5Var;
                                xn5 xn5Var2;
                                xn5 xn5Var3;
                                xn5 xn5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                of7 of7Var;
                                TLRPC.Photo photo;
                                byte b3 = b;
                                uv8 uv8Var = this.b;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = uv8Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                        profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                        profileActivity2.J1 = (byte) 0;
                                        xn5Var = ((e) profileActivity2).parentLayout;
                                        if (xn5Var != null) {
                                            xn5Var2 = ((e) profileActivity2).parentLayout;
                                            if (xn5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < xn5Var3.getFragmentStack().size(); i16++) {
                                                    xn5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) xn5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof ov1) && ((ov1) eVar).c() == profileActivity2.g1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new p31(a21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, ve6.J0(1, "TopicsDeleted")).j();
                                        }
                                        hdVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = uv8Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (fg7.s1(i14).x2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.j1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = uv8Var.b;
                                        int realPosition = profileActivity4.o0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.w2;
                                        if (profileActivity4.J2 == null || realPosition != 0) {
                                            if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().l2(userFull, true);
                                                profileActivity4.d4(false);
                                            }
                                            if (profileActivity4.o0.getRealCount() == 1) {
                                                profileActivity4.s3(true);
                                            }
                                            if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize x = vd4.x(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize x2 = vd4.x(F2.sizes, 1000, false, null, false);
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
                                                vi7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.c(new kh7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                            }
                                            bv8 bv8Var = profileActivity4.o0;
                                            ArrayList arrayList2 = bv8Var.Y0;
                                            ArrayList arrayList3 = bv8Var.W0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (of7Var = bv8Var.T0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    bv8Var.V0.remove(realPosition);
                                                    bv8Var.U0.remove(realPosition);
                                                    bv8Var.X0.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    bv8Var.Z0.remove(realPosition);
                                                    bv8Var.a1.remove(realPosition);
                                                    bv8Var.b1.remove(realPosition);
                                                    bv8Var.e1.delete(realPosition);
                                                    bv8Var.c1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        bv8Var.Q0 = (jq5) arrayList2.get(0);
                                                        bv8Var.R0 = null;
                                                        bv8Var.S0 = null;
                                                    }
                                                    bv8Var.E0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    of7Var.e(photo2.id);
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
                                                    profileActivity4.a.A0(0, m.getTop() - profileActivity4.c2(), q53.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.r0.a();
                                            if (profileActivity4.p6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                            }
                                            profileActivity4.p2 = (gl.P1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || gl.B1()) ? false : true;
                                            profileActivity4.J2 = null;
                                            profileActivity4.K2 = null;
                                            bv8 bv8Var2 = profileActivity4.o0;
                                            bv8Var2.I0 = true;
                                            bv8Var2.L0 = profileActivity4.L2;
                                            bv8Var2.r1 = null;
                                            bv8Var2.s1 = null;
                                            bv8Var2.setCreateThumbFromParent(false);
                                            profileActivity4.d4(true);
                                            profileActivity4.B3(false, true);
                                            nr7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = fg7.s5;
                                            notificationCenter.k(2, Integer.valueOf(fg7.s5));
                                            profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(ve6.M0(2131752562, null), null);
                        profileActivity.showDialog(hdVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        iu0.l(i9, profileActivity.e1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || r11.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            bv8 bv8Var = profileActivity.o0;
                            jq5 D = bv8Var.D(bv8Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                vd4.H(i8);
                                File L = vd4.L(D.f, z ? "mp4" : null, true, true);
                                if (z && !L.exists()) {
                                    L = new File(vd4.A(0), vd4.s("mp4", D.f));
                                }
                                if (L.exists()) {
                                    MediaController.g0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new ra((byte) 5, this, z));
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
                        q88 q88Var = new q88();
                        q88Var.I = profileActivity;
                        profileActivity.presentFragment(q88Var);
                        return;
                    }
                    if (i == 42) {
                        if (gl.g(profileActivity.getMessagesController().N2 + "/" + ogc.p(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))))) {
                            p31.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new jf1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new bl6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (fg7.s1(i3).x2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.o0.getRealPosition();
                            jq5 D2 = profileActivity.o0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                vd4.H(i4);
                                Drawable[] drawableArr = PhotoViewer.e9;
                                File L2 = vd4.L(D2.f, PhotoViewer.o0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    jq5 G = profileActivity.o0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    vd4.H(i5);
                                    str = vd4.L(G == null ? null : G.f, PhotoViewer.o0(G), true, true).getAbsolutePath();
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
                                profileActivity.X2();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        bv8 bv8Var2 = profileActivity.o0;
                        jq5 D3 = bv8Var2.D(bv8Var2.getRealPosition());
                        if (D3 != null) {
                            byte b3 = D3.p;
                            hd hdVar4 = alertDialog$Builder4.a;
                            if (b3 == 2) {
                                r6 = 0;
                                hdVar4.S = ve6.M0(2131754068, null);
                                hdVar4.U = ve6.M0(2131754070, null);
                            } else {
                                r6 = 0;
                                hdVar4.S = ve6.M0(2131754079, null);
                                hdVar4.U = ve6.M0(2131754081, null);
                            }
                            final byte b4 = 2;
                            alertDialog$Builder4.j(ve6.M0(2131751555, r6), new ed(this) { // from class: sv8
                                public final /* synthetic */ uv8 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // ed
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void r(hd hdVar32, int i13) {
                                    xn5 xn5Var;
                                    xn5 xn5Var2;
                                    xn5 xn5Var3;
                                    xn5 xn5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    of7 of7Var;
                                    TLRPC.Photo photo;
                                    byte b32 = b4;
                                    uv8 uv8Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = uv8Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                            profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                            profileActivity2.J1 = (byte) 0;
                                            xn5Var = ((e) profileActivity2).parentLayout;
                                            if (xn5Var != null) {
                                                xn5Var2 = ((e) profileActivity2).parentLayout;
                                                if (xn5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < xn5Var3.getFragmentStack().size(); i16++) {
                                                        xn5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) xn5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof ov1) && ((ov1) eVar).c() == profileActivity2.g1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new p31(a21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, ve6.J0(1, "TopicsDeleted")).j();
                                            }
                                            hdVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = uv8Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (fg7.s1(i14).x2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.j1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = uv8Var.b;
                                            int realPosition2 = profileActivity4.o0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.o0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.w2;
                                            if (profileActivity4.J2 == null || realPosition2 != 0) {
                                                if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().l2(userFull, true);
                                                    profileActivity4.d4(false);
                                                }
                                                if (profileActivity4.o0.getRealCount() == 1) {
                                                    profileActivity4.s3(true);
                                                }
                                                if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize x = vd4.x(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize x2 = vd4.x(F2.sizes, 1000, false, null, false);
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
                                                    vi7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.c(new kh7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                                }
                                                bv8 bv8Var3 = profileActivity4.o0;
                                                ArrayList arrayList2 = bv8Var3.Y0;
                                                ArrayList arrayList3 = bv8Var3.W0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (of7Var = bv8Var3.T0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        bv8Var3.V0.remove(realPosition2);
                                                        bv8Var3.U0.remove(realPosition2);
                                                        bv8Var3.X0.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        bv8Var3.Z0.remove(realPosition2);
                                                        bv8Var3.a1.remove(realPosition2);
                                                        bv8Var3.b1.remove(realPosition2);
                                                        bv8Var3.e1.delete(realPosition2);
                                                        bv8Var3.c1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            bv8Var3.Q0 = (jq5) arrayList2.get(0);
                                                            bv8Var3.R0 = null;
                                                            bv8Var3.S0 = null;
                                                        }
                                                        bv8Var3.E0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        of7Var.e(photo2.id);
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
                                                        profileActivity4.a.A0(0, m.getTop() - profileActivity4.c2(), q53.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.r0.a();
                                                if (profileActivity4.p6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                                }
                                                profileActivity4.p2 = (gl.P1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || gl.B1()) ? false : true;
                                                profileActivity4.J2 = null;
                                                profileActivity4.K2 = null;
                                                bv8 bv8Var22 = profileActivity4.o0;
                                                bv8Var22.I0 = true;
                                                bv8Var22.L0 = profileActivity4.L2;
                                                bv8Var22.r1 = null;
                                                bv8Var22.s1 = null;
                                                bv8Var22.setCreateThumbFromParent(false);
                                                profileActivity4.d4(true);
                                                profileActivity4.B3(false, true);
                                                nr7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = fg7.s5;
                                                notificationCenter.k(2, Integer.valueOf(fg7.s5));
                                                profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(ve6.M0(2131752562, r6), r6);
                            profileActivity.showDialog(hdVar4);
                            TextView textView4 = (TextView) hdVar4.c(-1);
                            if (textView4 != null) {
                                aub.X(textView4, ctb.q7, profileActivity.A0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.o0.getRealPosition();
                    TLRPC.Photo F = profileActivity.o0.F(realPosition2);
                    if (F != null) {
                        bv8 bv8Var3 = profileActivity.o0;
                        ArrayList arrayList = bv8Var3.c1;
                        ArrayList arrayList2 = bv8Var3.b1;
                        ArrayList arrayList3 = bv8Var3.a1;
                        ArrayList arrayList4 = bv8Var3.Z0;
                        ArrayList arrayList5 = bv8Var3.X0;
                        ArrayList arrayList6 = bv8Var3.V0;
                        ArrayList arrayList7 = bv8Var3.Y0;
                        ArrayList arrayList8 = bv8Var3.W0;
                        of7 of7Var = bv8Var3.T0;
                        if (of7Var != null) {
                            of7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            bv8Var3.d1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = bv8Var3.U0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            jq5 jq5Var = (jq5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, jq5Var);
                            jq5 jq5Var2 = (jq5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, jq5Var2);
                            jq5 jq5Var3 = (jq5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, jq5Var3);
                            mic micVar = (mic) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, micVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f2 = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f2);
                            bv8Var3.Q0 = (jq5) arrayList7.get(0);
                        }
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        bgc userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new cs8(this, userConfig, F, (byte) 5));
                        profileActivity.M.m(profileActivity.e1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize x = vd4.x(F.sizes, 800, false, null, false);
                        if (X14 != null) {
                            TLRPC.PhotoSize x2 = vd4.x(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = X14.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = x2.location;
                            userProfilePhoto.photo_big = x.location;
                            userConfig.v(X14);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            nr7.f(i7).k(nr7.j0, new Object[0]);
                            profileActivity.d4(true);
                        }
                        bv8 bv8Var4 = profileActivity.o0;
                        bv8Var4.E0.g();
                        bv8Var4.L();
                        return;
                    }
                    return;
                }
                i2 = 16;
            }
            profileActivity.R2(i == i2);
        }
    }
}
