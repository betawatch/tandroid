// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ud8 extends h9 {
    public boolean c;
    public final /* synthetic */ e83 d;
    public final /* synthetic */ ukb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ xd8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ zd8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud8(zd8 zd8Var, Context context, e83 e83Var, e83 e83Var2, ukb ukbVar, boolean z, boolean z2, boolean z3, Context context2, xd8 xd8Var, boolean[] zArr) {
        super(context, e83Var, true);
        this.x = zd8Var;
        this.d = e83Var2;
        this.e = ukbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = xd8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x0148, code lost:
    
        if (r1.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0134, code lost:
    
        if (r8.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x08fd, code lost:
    
        if (r2.bot_can_edit != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0928, code lost:
    
        if (r2.delete_stories != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0932, code lost:
    
        if (r0.delete_stories != false) goto L342;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b39  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0b00  */
    /* JADX WARN: Type inference failed for: r1v145, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v4 */
    @Override // h9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        TL_stories.StoryItem storyItem;
        e83 e83Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        yd8 yd8Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        e83 e83Var2;
        e83 e83Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final ud8 ud8Var;
        e83 e83Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        e83 e83Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        ArrayList arrayList;
        byte b;
        rf6 rf6Var;
        TLRPC.GroupCall groupCall;
        rf6 rf6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        e83 e83Var6;
        Context context;
        ArrayList arrayList2;
        TLObject tLObject;
        kgb kgbVar;
        an[] anVarArr;
        e83 e83Var7;
        Context context2;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet j1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        TLRPC.InputStickerSet j12;
        TL_stories.StoryItem storyItem3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat M03;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b2;
        e83 e83Var8;
        e83 e83Var9;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str4;
        int i5;
        TLRPC.Chat chat2;
        long j;
        boolean z;
        TLRPC.User user2;
        boolean z2;
        boolean z3;
        zd8 zd8Var = this.x;
        e83 e83Var10 = zd8Var.b0;
        yd8 yd8Var2 = zd8Var.o1;
        boolean z4 = this.h;
        Context context3 = this.r;
        final ukb ukbVar = this.e;
        final e83 e83Var11 = this.d;
        if (z4 || yd8Var2.b != null) {
            TL_stories.StoryItem storyItem4 = yd8Var2.a;
            if (yd8Var2.b != null) {
                storyItem = storyItem4;
                e83Var = e83Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, jh6.M0(2131752564, null), false, e83Var11).setOnClickListener(new pd8(this, (byte) 0));
            } else {
                storyItem = storyItem4;
                e83Var = e83Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(zd8Var.c1 || zd8Var.s1.g(zd8Var.b1)) || yd8Var2.f || (storyItem2 = yd8Var2.a) == null) {
                yd8Var = yd8Var2;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                uz5 uz5Var = new uz5(actionBarPopupWindow$ActionBarPopupWindowLayout2, e83Var);
                uz5Var.b(R.drawable.ic_ab_back, jh6.M0(2131753742, null), new jy2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                uz5Var.k();
                yd8Var = yd8Var2;
                beb A = zd8Var.getStoriesController().A(zd8Var.b1, true);
                beb A2 = zd8Var.s1.A(zd8Var.b1, false);
                boolean z5 = A2 != null && A2.a();
                e83 e83Var12 = e83Var;
                e83Var = e83Var12;
                uz5.e(uz5Var, A, hashSet, z5, new p98(this, e83Var, storyItem2, (byte) 3), new tv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) e83Var12, (byte) 16));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(uz5Var.I);
                c8 c8Var = new c8(0, e83Var, zd8Var.getContext(), false, false);
                zd8Var.e3 = c8Var;
                c8Var.k(jh6.M0(2131744381, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = zd8Var.e3;
                c8Var2.Q = new od8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                c8Var2.setOnClickListener(new pd8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(zd8Var.e3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(jwb.H8, e83Var, zd8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, b1f.o(-1, 8));
            }
            byte b4 = 13;
            if (zd8Var.c1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i6 = zd8Var.c2;
                cib cibVar = isEmpty ? new cib(3, i6, new ArrayList()) : new cib(i6, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                e83Var2 = e83Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, jh6.M0(2131742355, null), false, e83Var2);
                c.setSubtext(cibVar.toString());
                c.setOnClickListener(new n15(this, cibVar, storyItem, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                e83Var2 = e83Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (zd8Var.c1 || this.f) {
                l8 l8Var2 = new l8(jwb.H8, e83Var2, zd8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, b1f.o(-1, 8));
            }
            if (!zd8Var.C2 && !yd8Var.f && ((zd8Var.u0() || li7.s1(zd8Var.c2).l5()) && this.n)) {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, jh6.M0(zd8Var.u0() ? 2131751247 : 2131751179, null), false, e83Var2);
                zd8Var.S0 = c2;
                e83 e83Var13 = e83Var2;
                e83Var2 = e83Var13;
                c2.setOnClickListener(new gi(this, e83Var13, this.r, ukbVar, this.s, (byte) 12));
                if (zd8Var.s1.L(zd8Var.b1) && yd8Var.e && !uma.b()) {
                    zd8Var.S0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem5 = yd8Var.a;
            if (storyItem5 == null || !yd8Var.e || yd8Var.f || !(storyItem5.pinned || zd8Var.v0())) {
                e83Var3 = e83Var2;
            } else {
                e83Var3 = e83Var2;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, jh6.M0(2131744247, null), false, e83Var2).setOnClickListener(new gi(this, this.r, storyItem, ukbVar, this.s, (byte) 13));
            }
            if ((zd8Var.c1 || (zd8Var.d1 && li7.s1(zd8Var.c2).O1().g(storyItem.dialogId))) && !yd8Var.f) {
                boolean z6 = storyItem.pinned;
                boolean z7 = !z6;
                if (zd8Var.c1) {
                    if (z6) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745565;
                        str = null;
                    }
                    M0 = jh6.M0(i, str);
                } else {
                    M0 = jh6.M0(!z6 ? 2131745566 : 2131745970, null);
                }
                e83 e83Var14 = e83Var3;
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, e83Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                l93 l93Var = new l93(this, storyItem, z7, e83Var14, (byte) 5);
                ud8Var = this;
                e83Var4 = e83Var14;
                c3.setOnClickListener(l93Var);
            } else {
                ud8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                e83Var4 = e83Var3;
            }
            ud8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (zd8Var.C2 || yd8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                e83Var5 = e83Var4;
            } else {
                if (yd8Var.e) {
                    i3 = 2131745564;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745595;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                e83Var5 = e83Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, jh6.M0(i3, str3), false, e83Var5).setOnClickListener(new pd8(ud8Var, (byte) 11));
            }
            if (!li7.s1(zd8Var.c2).N3() && !yd8Var.f && !zd8Var.d1) {
                zd8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (zd8Var.d1 && zd8Var.u2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, jh6.M0(2131751721, null), false, e83Var5).setOnClickListener(new pd8(ud8Var, (byte) 12));
            }
            if (zd8Var.u2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, jh6.M0(2131752957, null), false, e83Var5).setOnClickListener(new pd8(ud8Var, b4));
            }
            TL_stories.StoryItem storyItem6 = yd8Var.a;
            if (storyItem6 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem6.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (rf6Var2 = rf6.N) != null && rf6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    rf6 rf6Var3 = rf6.N;
                    boolean z8 = rf6Var3 != null && rf6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = jh6.M0(2131743423, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = jh6.M0(2131748041, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, e83Var5).setOnClickListener(new x6((byte) 6, ud8Var, z8));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, jh6.M0(2131754747, str2), false, e83Var5).setOnClickListener(new pd8(ud8Var, (byte) 14));
                }
            }
            if (yd8Var.f) {
                final byte b5 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, jh6.M0(2131746880, null), false, e83Var5).setOnClickListener(new View.OnClickListener(ud8Var) { // from class: qd8
                    public final /* synthetic */ ud8 b;

                    {
                        this.b = ud8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        ukb ukbVar2 = ukbVar;
                        ud8 ud8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                ud8 ud8Var3 = ud8Var2.x.T0;
                                if (ud8Var3 != null) {
                                    ud8Var3.a();
                                }
                                ukbVar2.S();
                                break;
                            default:
                                ud8 ud8Var4 = ud8Var2.x.T0;
                                if (ud8Var4 != null) {
                                    ud8Var4.a();
                                }
                                ukbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (yd8Var.f && (zd8Var.b1 == djc.h(zd8Var.c2).e() || ve2.w(14, li7.s1(zd8Var.c2).M0(Long.valueOf(-zd8Var.b1))) || ((rf6Var = ukbVar.B0) != null && yd8Var.i(rf6Var.j()) && (groupCall = ukbVar.B0.s) != null && groupCall.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, jh6.M0(2131748517, null), false, e83Var5).setOnClickListener(new rd8(ud8Var, e83Var5, ukbVar, (byte) 0));
            }
            if (yd8Var.f) {
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, jh6.M0(2131748547, null), false, e83Var5);
                int i7 = jwb.q7;
                c4.i(0.12f, i7);
                c4.d(e83Var5.j(i7), e83Var5.j(i7));
                c4.setOnClickListener(new rd8(ud8Var, e83Var5, ukbVar, (byte) 1));
            }
            if (!yd8Var.f) {
                if (!zd8Var.c1) {
                    meb O1 = li7.s1(zd8Var.c2).O1();
                    TL_stories.StoryItem storyItem7 = yd8Var.a;
                    int i8 = O1.a;
                    if (storyItem7 != null) {
                        if (storyItem7.dialogId != djc.h(i8).e()) {
                            if (storyItem7.dialogId > 0) {
                                TLRPC.User X1 = li7.s1(i8).X1(Long.valueOf(storyItem7.dialogId));
                                if (X1 != null) {
                                    if (X1.bot) {
                                    }
                                }
                            }
                            if (storyItem7.dialogId < 0) {
                                TLRPC.Chat M04 = li7.s1(i8).M0(Long.valueOf(-storyItem7.dialogId));
                                if (M04 != null) {
                                    if (!M04.creator) {
                                        boolean z9 = storyItem7.out;
                                        if (z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = M04.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = M04.admin_rights;
                                            if (tL_chatAdminRights2 != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList = null;
                actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, jh6.M0(2131751557, null), false, e83Var5);
                int i9 = jwb.q7;
                c5.i(0.12f, i9);
                c5.d(e83Var5.j(i9), e83Var5.j(i9));
                b = 1;
                c5.setOnClickListener(new pd8(ud8Var, b));
                r22 = (yd8Var != null || (storyItem3 = yd8Var.a) == null || (messageMedia = storyItem3.media) == null || (!ca7.W2(messageMedia.document) && ((photo = yd8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (yd8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem8 = yd8Var.a;
                    if (storyItem8 != null && storyItem8.media_areas != null) {
                        for (int i10 = 0; i10 < yd8Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = yd8Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = pm.e(zd8Var.c2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (j12 = ca7.j1(e)) != null && !hashSet2.contains(Long.valueOf(j12.id))) {
                                        hashSet2.add(Long.valueOf(j12.id));
                                        arrayList4.add(j12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem9 = yd8Var.a;
                    if (storyItem9 == null || (arrayList3 = storyItem9.entities) == null || arrayList3.isEmpty()) {
                        leb lebVar = yd8Var.b;
                        if (lebVar != null && (kgbVar = lebVar.c) != null) {
                            if (kgbVar.T0 != null) {
                                for (int i11 = 0; i11 < yd8Var.b.c.T0.size(); i11++) {
                                    umc umcVar = (umc) yd8Var.b.c.T0.get(i11);
                                    if (umcVar.a == 4 && (mediaArea = umcVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = pm.e(zd8Var.c2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (j1 = ca7.j1(e2)) != null && !hashSet2.contains(Long.valueOf(j1.id))) {
                                                hashSet2.add(Long.valueOf(j1.id));
                                                arrayList4.add(j1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = yd8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (anVarArr = (an[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), an.class)) != null) {
                                int i12 = 0;
                                while (i12 < anVarArr.length) {
                                    an anVar = anVarArr[i12];
                                    TLRPC.Document document = anVar.document;
                                    if (document == null) {
                                        e83Var7 = e83Var5;
                                        document = pm.e(zd8Var.c2, anVar.documentId);
                                    } else {
                                        e83Var7 = e83Var5;
                                    }
                                    if (document == null) {
                                        context2 = context3;
                                    } else {
                                        TLRPC.InputStickerSet j13 = ca7.j1(document);
                                        context2 = context3;
                                        if (!hashSet2.contains(Long.valueOf(j13.id))) {
                                            hashSet2.add(Long.valueOf(j13.id));
                                            arrayList4.add(j13);
                                        }
                                    }
                                    i12++;
                                    context3 = context2;
                                    e83Var5 = e83Var7;
                                }
                            }
                        }
                    } else {
                        for (int i13 = 0; i13 < yd8Var.a.entities.size(); i13++) {
                            TLRPC.MessageEntity messageEntity = yd8Var.a.entities.get(i13);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = pm.e(zd8Var.c2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet j14 = ca7.j1(document2);
                                    if (!hashSet2.contains(Long.valueOf(j14.id))) {
                                        hashSet2.add(Long.valueOf(j14.id));
                                        arrayList4.add(j14);
                                    }
                                }
                            }
                        }
                    }
                    e83Var6 = e83Var5;
                    context = context3;
                    arrayList2 = arrayList4;
                } else {
                    e83Var6 = e83Var5;
                    context = context3;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r22 == 0 || z10) {
                    e83 e83Var15 = e83Var6;
                    l8 l8Var3 = new l8(jwb.H8, e83Var15, context);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, b1f.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = yd8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    cgb cgbVar = new cgb(ud8Var.r, zd8Var.c2, tLObject, yd8Var.a, r22, arrayList2, e83Var15);
                    cgbVar.setOnClickListener(new gx5(ud8Var, cgbVar, (byte) 22));
                    cgbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(cgbVar, b1f.o(-1, -2));
                }
                return;
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = pw7.p(zd8Var.b1, 0L, false);
            boolean e0 = NotificationsCustomSettingsActivity.e0(zd8Var.c2, zd8Var.b1);
            long j2 = zd8Var.b1;
            int i14 = zd8Var.c2;
            if (j2 > 0) {
                ?? X12 = li7.s1(i14).X1(Long.valueOf(zd8Var.b1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = li7.s1(i14).M0(Long.valueOf(-zd8Var.b1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : rjc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (rjc.C(zd8Var.b1) || zd8Var.u0()) {
                b2 = 5;
                e83Var8 = e83Var11;
                ud8Var = this;
            } else {
                if (e0) {
                    chat2 = M03;
                    j = 0;
                    c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, jh6.M0(2131747521, null), false, e83Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: sd8
                        public final /* synthetic */ ud8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            e83 e83Var16 = e83Var11;
                            String str7 = p;
                            ud8 ud8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    zd8 zd8Var2 = ud8Var2.x;
                                    li7.s1(zd8Var2.c2).Z3.edit().putBoolean("stories_" + str7, false).apply();
                                    pw7.n(zd8Var2.c2).c0(zd8Var2.b1, 0L, true);
                                    e41 V = new m41(zd8Var2.C0, e83Var16).V(Arrays.asList(tLObject2), am.V2(jh6.a0("NotificationsStoryMutedHint", null, 2131747520, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    ud8 ud8Var3 = zd8Var2.T0;
                                    if (ud8Var3 != null) {
                                        ud8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    zd8 zd8Var3 = ud8Var2.x;
                                    li7.s1(zd8Var3.c2).Z3.edit().putBoolean("stories_" + str7, true).apply();
                                    pw7.n(zd8Var3.c2).c0(zd8Var3.b1, 0L, true);
                                    e41 V2 = new m41(zd8Var3.C0, e83Var16).V(Arrays.asList(tLObject2), am.V2(jh6.a0("NotificationsStoryUnmutedHint", null, 2131747517, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    ud8 ud8Var4 = zd8Var3.T0;
                                    if (ud8Var4 != null) {
                                        ud8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    e83Var8 = e83Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    chat2 = M03;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, jh6.M0(2131747518, null), false, e83Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: sd8
                        public final /* synthetic */ ud8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            e83 e83Var16 = e83Var11;
                            String str7 = p;
                            ud8 ud8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    zd8 zd8Var2 = ud8Var2.x;
                                    li7.s1(zd8Var2.c2).Z3.edit().putBoolean("stories_" + str7, false).apply();
                                    pw7.n(zd8Var2.c2).c0(zd8Var2.b1, 0L, true);
                                    e41 V = new m41(zd8Var2.C0, e83Var16).V(Arrays.asList(tLObject2), am.V2(jh6.a0("NotificationsStoryMutedHint", null, 2131747520, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    ud8 ud8Var3 = zd8Var2.T0;
                                    if (ud8Var3 != null) {
                                        ud8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    zd8 zd8Var3 = ud8Var2.x;
                                    li7.s1(zd8Var3.c2).Z3.edit().putBoolean("stories_" + str7, true).apply();
                                    pw7.n(zd8Var3.c2).c0(zd8Var3.b1, 0L, true);
                                    e41 V2 = new m41(zd8Var3.C0, e83Var16).V(Arrays.asList(tLObject2), am.V2(jh6.a0("NotificationsStoryUnmutedHint", null, 2131747517, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    ud8 ud8Var4 = zd8Var3.T0;
                                    if (ud8Var4 != null) {
                                        ud8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    e83Var8 = e83Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                rx6.d0(zd8Var.c2).P0(true);
                boolean z11 = (user2 == null || user2.contact || !rx6.d0(zd8Var.c2).I(zd8Var.b1)) ? z : true;
                if (zd8Var.b1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || ve2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    ud8Var = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, jh6.M0(2131744324, null), false, e83Var8).setOnClickListener(new pd8(ud8Var, (byte) 3));
                } else {
                    ud8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, jh6.M0(2131743488, null), false, e83Var8).setOnClickListener(new pd8(ud8Var, b2));
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, jh6.M0(2131754138, null), false, e83Var8).setOnClickListener(new pd8(ud8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (yd8Var2.f) {
                e83Var9 = e83Var8;
                final byte b8 = 1;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, jh6.M0(2131746880, null), false, e83Var8).setOnClickListener(new View.OnClickListener(ud8Var) { // from class: qd8
                    public final /* synthetic */ ud8 b;

                    {
                        this.b = ud8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        ukb ukbVar2 = ukbVar;
                        ud8 ud8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                ud8 ud8Var3 = ud8Var2.x.T0;
                                if (ud8Var3 != null) {
                                    ud8Var3.a();
                                }
                                ukbVar2.S();
                                break;
                            default:
                                ud8 ud8Var4 = ud8Var2.x.T0;
                                if (ud8Var4 != null) {
                                    ud8Var4.a();
                                }
                                ukbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                e83Var9 = e83Var8;
            }
            if (li7.s1(zd8Var.c2).N3() || !yd8Var2.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = li7.s1(zd8Var.c2).T3;
                int i15 = 2131744082;
                if (djc.h(zd8Var.c2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i15 = 2131744085;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M05 = jh6.M0(i15, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M05, false, e83Var10).setOnClickListener(new x6(b2, zd8Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = zd8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    oc8 oc8Var = new oc8(zd8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = am.M(24.0f);
                    int M2 = am.M(24.0f);
                    oc8Var.e = M;
                    oc8Var.f = M2;
                    int M3 = am.M(1.0f);
                    int i16 = -am.M(2.0f);
                    oc8Var.s = M3;
                    oc8Var.w = i16;
                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, jh6.M0(2131744082, null), false, e83Var10);
                    c8.setOnClickListener(new hc8(zd8Var, (byte) 11));
                    c8.setIcon(oc8Var);
                }
            }
            if (zd8Var.C2 || !zd8Var.s2 || yd8Var2.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                e83Var5 = e83Var9;
            } else {
                if (djc.h(zd8Var.c2).p()) {
                    e83Var5 = e83Var9;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, jh6.M0(2131745585, null), false, e83Var5).setOnClickListener(new pd8(ud8Var, (byte) 6));
                } else {
                    e83Var5 = e83Var9;
                    if (!li7.s1(zd8Var.c2).N3()) {
                        Drawable drawable2 = context3.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        oc8 oc8Var2 = new oc8(context3.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, jh6.M0(2131745585, null), false, e83Var5);
                        c9.setIcon(oc8Var2);
                        c9.setOnClickListener(new n15(ud8Var, c9, ukbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!li7.s1(zd8Var.c2).N3() && !zd8Var.d1) {
                zd8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (zd8Var.u2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, jh6.M0(2131751721, null), false, e83Var5).setOnClickListener(new pd8(ud8Var, (byte) 7));
            }
            if (zd8Var.u2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, jh6.M0(2131752957, null), false, e83Var5).setOnClickListener(new pd8(ud8Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem10 = yd8Var2.a;
            if (storyItem10 != null) {
                if (storyItem10.translated && TextUtils.equals(storyItem10.translatedLng, xbc.C0())) {
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, jh6.M0(2131749034, null), false, e83Var5).setOnClickListener(new pd8(ud8Var, (byte) 9));
                } else {
                    hdc hdcVar = li7.s1(zd8Var.c2).l4;
                    TL_stories.StoryItem storyItem11 = yd8Var2.a;
                    hdcVar.getClass();
                    if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !ay3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, xbc.C0())) || ((str4 = storyItem11.detectedLng) != null && !hdcVar.w(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, jh6.M0(2131743530, null), false, e83Var5).setOnClickListener(new pd8(ud8Var, (byte) 10));
                        ud8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, yd8Var2.a);
                        if (!zd8Var.C2 && !rjc.C(zd8Var.b1) && !zd8Var.u0()) {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, jh6.M0(2131745886, null), false, e83Var5).setOnClickListener(new rd8(ud8Var, ukbVar, e83Var5));
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        yd8Var = yd8Var2;
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            ud8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, yd8Var2.a);
            if (!zd8Var.C2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, jh6.M0(2131745886, null), false, e83Var5).setOnClickListener(new rd8(ud8Var, ukbVar, e83Var5));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            yd8Var = yd8Var2;
        }
        b = 1;
        arrayList = null;
        if (yd8Var != null) {
        }
        if (yd8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r22 == 0) {
        }
        e83 e83Var152 = e83Var6;
        l8 l8Var32 = new l8(jwb.H8, e83Var152, context);
        l8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var32, b1f.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = yd8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        cgb cgbVar2 = new cgb(ud8Var.r, zd8Var.c2, tLObject, yd8Var.a, r22, arrayList2, e83Var152);
        cgbVar2.setOnClickListener(new gx5(ud8Var, cgbVar2, (byte) 22));
        cgbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(cgbVar2, b1f.o(-1, -2));
    }

    @Override // h9
    public final void k() {
        if (!this.c && !this.w[0]) {
            am.f3(new kd8(this, (byte) 3));
        }
        zd8 zd8Var = this.x;
        zd8Var.T0 = null;
        zd8Var.S0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        yd8 yd8Var;
        boolean z2 = this.f;
        zd8 zd8Var = this.x;
        if (!z2 || ((yd8Var = zd8Var.o1) != null && yd8Var.b != null)) {
            zd8Var.c3 = null;
            zd8Var.d3 = null;
            return;
        }
        Context context = zd8Var.getContext();
        xq8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final it4 it4Var = new it4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 16);
        x27 x27Var = new x27((byte) 22);
        c8[] c8VarArr = new c8[5];
        x27Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        x27Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, jh6.M0(2131753742, null), false, null);
        c.setOnClickListener(new f80(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(am.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (jh6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = am.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        x27Var.c = x7Var;
        x7Var.setMinimumWidth(am.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new ia2(it4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, b1f.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(am.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (jh6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = am.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, jh6.M0(2131744839, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: dj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                it4 it4Var2 = it4Var;
                switch (b3) {
                    case 0:
                        it4Var2.H(true, true, 0.2f);
                        break;
                    case 1:
                        it4Var2.H(true, true, 0.5f);
                        break;
                    case 2:
                        it4Var2.H(true, true, 1.0f);
                        break;
                    case 3:
                        it4Var2.H(true, true, 1.5f);
                        break;
                    default:
                        it4Var2.H(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, jh6.M0(2131744842, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: dj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                it4 it4Var2 = it4Var;
                switch (b32) {
                    case 0:
                        it4Var2.H(true, true, 0.2f);
                        break;
                    case 1:
                        it4Var2.H(true, true, 0.5f);
                        break;
                    case 2:
                        it4Var2.H(true, true, 1.0f);
                        break;
                    case 3:
                        it4Var2.H(true, true, 1.5f);
                        break;
                    default:
                        it4Var2.H(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, jh6.M0(2131744843, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: dj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                it4 it4Var2 = it4Var;
                switch (b32) {
                    case 0:
                        it4Var2.H(true, true, 0.2f);
                        break;
                    case 1:
                        it4Var2.H(true, true, 0.5f);
                        break;
                    case 2:
                        it4Var2.H(true, true, 1.0f);
                        break;
                    case 3:
                        it4Var2.H(true, true, 1.5f);
                        break;
                    default:
                        it4Var2.H(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, jh6.M0(2131744846, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: dj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                it4 it4Var2 = it4Var;
                switch (b32) {
                    case 0:
                        it4Var2.H(true, true, 0.2f);
                        break;
                    case 1:
                        it4Var2.H(true, true, 0.5f);
                        break;
                    case 2:
                        it4Var2.H(true, true, 1.0f);
                        break;
                    case 3:
                        it4Var2.H(true, true, 1.5f);
                        break;
                    default:
                        it4Var2.H(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, jh6.M0(2131744840, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: dj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                it4 it4Var2 = it4Var;
                switch (b32) {
                    case 0:
                        it4Var2.H(true, true, 0.2f);
                        break;
                    case 1:
                        it4Var2.H(true, true, 0.5f);
                        break;
                    case 2:
                        it4Var2.H(true, true, 1.0f);
                        break;
                    case 3:
                        it4Var2.H(true, true, 1.5f);
                        break;
                    default:
                        it4Var2.H(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        zd8Var.c3 = x27Var;
        x27Var.C0(true, ukb.B1);
        Context context2 = zd8Var.getContext();
        e83 e83Var = this.d;
        c8 c8Var = new c8(0, e83Var, context2, false, false);
        zd8Var.d3 = c8Var;
        c8Var.k(jh6.M0(2131744847, null), R.drawable.msg_speed, null);
        zd8Var.a1(true);
        zd8Var.d3.setMinimumWidth(am.M(196.0f));
        zd8Var.d3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(zd8Var.d3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) zd8Var.d3.getLayoutParams();
        if (jh6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = am.M(48.0f);
        zd8Var.d3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) zd8Var.c3.b);
        c8 c8Var2 = zd8Var.d3;
        c8Var2.Q = new od8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new pd8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(jwb.H8, e83Var, zd8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, b1f.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        zd8 zd8Var = this.x;
        if (!zd8Var.d1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = li7.s1(zd8Var.c2).M0(Long.valueOf(-zd8Var.b1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = li7.s1(zd8Var.c2).N0(M0.id);
        if (N0 == null) {
            N0 = zk7.a0(zd8Var.c2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, jh6.M0(2131743113, null), false, this.d).setOnClickListener(new vg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 14));
    }
}
