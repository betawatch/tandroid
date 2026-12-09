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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class de8 extends h9 {
    public boolean c;
    public final /* synthetic */ g83 d;
    public final /* synthetic */ zkb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ ge8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ ie8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de8(ie8 ie8Var, Context context, g83 g83Var, g83 g83Var2, zkb zkbVar, boolean z, boolean z2, boolean z3, Context context2, ge8 ge8Var, boolean[] zArr) {
        super(context, g83Var, true);
        this.x = ie8Var;
        this.d = g83Var2;
        this.e = zkbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = ge8Var;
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
    /* JADX WARN: Code restructure failed: missing block: B:411:0x08fc, code lost:
    
        if (r2.bot_can_edit != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0927, code lost:
    
        if (r2.delete_stories != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0931, code lost:
    
        if (r0.delete_stories != false) goto L342;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b38  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0aff  */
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
        g83 g83Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        he8 he8Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        g83 g83Var2;
        g83 g83Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final de8 de8Var;
        g83 g83Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        g83 g83Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        ArrayList arrayList;
        byte b;
        sf6 sf6Var;
        TLRPC.GroupCall groupCall;
        sf6 sf6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        g83 g83Var6;
        Context context;
        ArrayList arrayList2;
        TLObject tLObject;
        pgb pgbVar;
        bn[] bnVarArr;
        g83 g83Var7;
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
        g83 g83Var8;
        g83 g83Var9;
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
        ie8 ie8Var = this.x;
        g83 g83Var10 = ie8Var.b0;
        he8 he8Var2 = ie8Var.o1;
        boolean z4 = this.h;
        Context context3 = this.r;
        final zkb zkbVar = this.e;
        final g83 g83Var11 = this.d;
        if (z4 || he8Var2.b != null) {
            TL_stories.StoryItem storyItem4 = he8Var2.a;
            if (he8Var2.b != null) {
                storyItem = storyItem4;
                g83Var = g83Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, kh6.M0(2131752563, null), false, g83Var11).setOnClickListener(new yd8(this, (byte) 0));
            } else {
                storyItem = storyItem4;
                g83Var = g83Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(ie8Var.c1 || ie8Var.s1.g(ie8Var.b1)) || he8Var2.f || (storyItem2 = he8Var2.a) == null) {
                he8Var = he8Var2;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                wz5 wz5Var = new wz5(actionBarPopupWindow$ActionBarPopupWindowLayout2, g83Var);
                wz5Var.b(R.drawable.ic_ab_back, kh6.M0(2131753741, null), new my2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                wz5Var.k();
                he8Var = he8Var2;
                geb A = ie8Var.getStoriesController().A(ie8Var.b1, true);
                geb A2 = ie8Var.s1.A(ie8Var.b1, false);
                boolean z5 = A2 != null && A2.a();
                g83 g83Var12 = g83Var;
                g83Var = g83Var12;
                wz5.e(wz5Var, A, hashSet, z5, new wd8(this, g83Var, storyItem2), new tv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) g83Var12, (byte) 16));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(wz5Var.I);
                c8 c8Var = new c8(0, g83Var, ie8Var.getContext(), false, false);
                ie8Var.e3 = c8Var;
                c8Var.k(kh6.M0(2131744395, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = ie8Var.e3;
                c8Var2.Q = new xd8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                c8Var2.setOnClickListener(new yd8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(ie8Var.e3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(nwb.H8, g83Var, ie8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, k1f.o(-1, 8));
            }
            byte b4 = 13;
            if (ie8Var.c1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i6 = ie8Var.c2;
                iib iibVar = isEmpty ? new iib(3, i6, new ArrayList()) : new iib(i6, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                g83Var2 = g83Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, kh6.M0(2131742369, null), false, g83Var2);
                c.setSubtext(iibVar.toString());
                c.setOnClickListener(new n15(this, iibVar, storyItem, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                g83Var2 = g83Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (ie8Var.c1 || this.f) {
                l8 l8Var2 = new l8(nwb.H8, g83Var2, ie8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, k1f.o(-1, 8));
            }
            if (!ie8Var.C2 && !he8Var.f && ((ie8Var.u0() || xi7.s1(ie8Var.c2).l5()) && this.n)) {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, kh6.M0(ie8Var.u0() ? 2131751246 : 2131751178, null), false, g83Var2);
                ie8Var.S0 = c2;
                g83 g83Var13 = g83Var2;
                g83Var2 = g83Var13;
                c2.setOnClickListener(new hi(this, g83Var13, this.r, zkbVar, this.s, (byte) 12));
                if (ie8Var.s1.L(ie8Var.b1) && he8Var.e && !bna.b()) {
                    ie8Var.S0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem5 = he8Var.a;
            if (storyItem5 == null || !he8Var.e || he8Var.f || !(storyItem5.pinned || ie8Var.v0())) {
                g83Var3 = g83Var2;
            } else {
                g83Var3 = g83Var2;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, kh6.M0(2131744261, null), false, g83Var2).setOnClickListener(new hi(this, this.r, storyItem, zkbVar, this.s, (byte) 13));
            }
            if ((ie8Var.c1 || (ie8Var.d1 && xi7.s1(ie8Var.c2).O1().g(storyItem.dialogId))) && !he8Var.f) {
                boolean z6 = storyItem.pinned;
                boolean z7 = !z6;
                if (ie8Var.c1) {
                    if (z6) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745573;
                        str = null;
                    }
                    M0 = kh6.M0(i, str);
                } else {
                    M0 = kh6.M0(!z6 ? 2131745574 : 2131745978, null);
                }
                g83 g83Var14 = g83Var3;
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, g83Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                n93 n93Var = new n93(this, storyItem, z7, g83Var14, (byte) 5);
                de8Var = this;
                g83Var4 = g83Var14;
                c3.setOnClickListener(n93Var);
            } else {
                de8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                g83Var4 = g83Var3;
            }
            de8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (ie8Var.C2 || he8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                g83Var5 = g83Var4;
            } else {
                if (he8Var.e) {
                    i3 = 2131745572;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745603;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                g83Var5 = g83Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, kh6.M0(i3, str3), false, g83Var5).setOnClickListener(new yd8(de8Var, (byte) 11));
            }
            if (!xi7.s1(ie8Var.c2).N3() && !he8Var.f && !ie8Var.d1) {
                ie8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (ie8Var.d1 && ie8Var.u2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, kh6.M0(2131751720, null), false, g83Var5).setOnClickListener(new yd8(de8Var, (byte) 12));
            }
            if (ie8Var.u2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, kh6.M0(2131752956, null), false, g83Var5).setOnClickListener(new yd8(de8Var, b4));
            }
            TL_stories.StoryItem storyItem6 = he8Var.a;
            if (storyItem6 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem6.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (sf6Var2 = sf6.N) != null && sf6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    sf6 sf6Var3 = sf6.N;
                    boolean z8 = sf6Var3 != null && sf6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = kh6.M0(2131743437, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = kh6.M0(2131748049, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, g83Var5).setOnClickListener(new x6((byte) 6, de8Var, z8));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, kh6.M0(2131754747, str2), false, g83Var5).setOnClickListener(new yd8(de8Var, (byte) 14));
                }
            }
            if (he8Var.f) {
                final byte b5 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, kh6.M0(2131746888, null), false, g83Var5).setOnClickListener(new View.OnClickListener(de8Var) { // from class: zd8
                    public final /* synthetic */ de8 b;

                    {
                        this.b = de8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        zkb zkbVar2 = zkbVar;
                        de8 de8Var2 = this.b;
                        switch (b6) {
                            case 0:
                                de8 de8Var3 = de8Var2.x.T0;
                                if (de8Var3 != null) {
                                    de8Var3.a();
                                }
                                zkbVar2.S();
                                break;
                            default:
                                de8 de8Var4 = de8Var2.x.T0;
                                if (de8Var4 != null) {
                                    de8Var4.a();
                                }
                                zkbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (he8Var.f && (ie8Var.b1 == njc.h(ie8Var.c2).e() || we2.w(14, xi7.s1(ie8Var.c2).M0(Long.valueOf(-ie8Var.b1))) || ((sf6Var = zkbVar.B0) != null && he8Var.i(sf6Var.j()) && (groupCall = zkbVar.B0.s) != null && groupCall.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, kh6.M0(2131748525, null), false, g83Var5).setOnClickListener(new ae8(de8Var, g83Var5, zkbVar, (byte) 0));
            }
            if (he8Var.f) {
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, kh6.M0(2131748555, null), false, g83Var5);
                int i7 = nwb.q7;
                c4.i(0.12f, i7);
                c4.d(g83Var5.j(i7), g83Var5.j(i7));
                c4.setOnClickListener(new ae8(de8Var, g83Var5, zkbVar, (byte) 1));
            }
            if (!he8Var.f) {
                if (!ie8Var.c1) {
                    reb O1 = xi7.s1(ie8Var.c2).O1();
                    TL_stories.StoryItem storyItem7 = he8Var.a;
                    int i8 = O1.a;
                    if (storyItem7 != null) {
                        if (storyItem7.dialogId != njc.h(i8).e()) {
                            if (storyItem7.dialogId > 0) {
                                TLRPC.User X1 = xi7.s1(i8).X1(Long.valueOf(storyItem7.dialogId));
                                if (X1 != null) {
                                    if (X1.bot) {
                                    }
                                }
                            }
                            if (storyItem7.dialogId < 0) {
                                TLRPC.Chat M04 = xi7.s1(i8).M0(Long.valueOf(-storyItem7.dialogId));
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
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, kh6.M0(2131751556, null), false, g83Var5);
                int i9 = nwb.q7;
                c5.i(0.12f, i9);
                c5.d(g83Var5.j(i9), g83Var5.j(i9));
                b = 1;
                c5.setOnClickListener(new yd8(de8Var, b));
                r22 = (he8Var != null || (storyItem3 = he8Var.a) == null || (messageMedia = storyItem3.media) == null || (!pa7.W2(messageMedia.document) && ((photo = he8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (he8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem8 = he8Var.a;
                    if (storyItem8 != null && storyItem8.media_areas != null) {
                        for (int i10 = 0; i10 < he8Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = he8Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = qm.e(ie8Var.c2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (j12 = pa7.j1(e)) != null && !hashSet2.contains(Long.valueOf(j12.id))) {
                                        hashSet2.add(Long.valueOf(j12.id));
                                        arrayList4.add(j12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem9 = he8Var.a;
                    if (storyItem9 == null || (arrayList3 = storyItem9.entities) == null || arrayList3.isEmpty()) {
                        qeb qebVar = he8Var.b;
                        if (qebVar != null && (pgbVar = qebVar.c) != null) {
                            if (pgbVar.T0 != null) {
                                for (int i11 = 0; i11 < he8Var.b.c.T0.size(); i11++) {
                                    enc encVar = (enc) he8Var.b.c.T0.get(i11);
                                    if (encVar.a == 4 && (mediaArea = encVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = qm.e(ie8Var.c2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (j1 = pa7.j1(e2)) != null && !hashSet2.contains(Long.valueOf(j1.id))) {
                                                hashSet2.add(Long.valueOf(j1.id));
                                                arrayList4.add(j1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = he8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), bn.class)) != null) {
                                int i12 = 0;
                                while (i12 < bnVarArr.length) {
                                    bn bnVar = bnVarArr[i12];
                                    TLRPC.Document document = bnVar.document;
                                    if (document == null) {
                                        g83Var7 = g83Var5;
                                        document = qm.e(ie8Var.c2, bnVar.documentId);
                                    } else {
                                        g83Var7 = g83Var5;
                                    }
                                    if (document == null) {
                                        context2 = context3;
                                    } else {
                                        TLRPC.InputStickerSet j13 = pa7.j1(document);
                                        context2 = context3;
                                        if (!hashSet2.contains(Long.valueOf(j13.id))) {
                                            hashSet2.add(Long.valueOf(j13.id));
                                            arrayList4.add(j13);
                                        }
                                    }
                                    i12++;
                                    context3 = context2;
                                    g83Var5 = g83Var7;
                                }
                            }
                        }
                    } else {
                        for (int i13 = 0; i13 < he8Var.a.entities.size(); i13++) {
                            TLRPC.MessageEntity messageEntity = he8Var.a.entities.get(i13);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = qm.e(ie8Var.c2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet j14 = pa7.j1(document2);
                                    if (!hashSet2.contains(Long.valueOf(j14.id))) {
                                        hashSet2.add(Long.valueOf(j14.id));
                                        arrayList4.add(j14);
                                    }
                                }
                            }
                        }
                    }
                    g83Var6 = g83Var5;
                    context = context3;
                    arrayList2 = arrayList4;
                } else {
                    g83Var6 = g83Var5;
                    context = context3;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r22 == 0 || z10) {
                    g83 g83Var15 = g83Var6;
                    l8 l8Var3 = new l8(nwb.H8, g83Var15, context);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, k1f.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = he8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    hgb hgbVar = new hgb(de8Var.r, ie8Var.c2, tLObject, he8Var.a, r22, arrayList2, g83Var15);
                    hgbVar.setOnClickListener(new ix5(de8Var, hgbVar, (byte) 22));
                    hgbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(hgbVar, k1f.o(-1, -2));
                }
                return;
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = cx7.p(ie8Var.b1, 0L, false);
            boolean d0 = NotificationsCustomSettingsActivity.d0(ie8Var.c2, ie8Var.b1);
            long j2 = ie8Var.b1;
            int i14 = ie8Var.c2;
            if (j2 > 0) {
                ?? X12 = xi7.s1(i14).X1(Long.valueOf(ie8Var.b1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = xi7.s1(i14).M0(Long.valueOf(-ie8Var.b1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : bkc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (bkc.C(ie8Var.b1) || ie8Var.u0()) {
                b2 = 5;
                g83Var8 = g83Var11;
                de8Var = this;
            } else {
                if (d0) {
                    chat2 = M03;
                    j = 0;
                    c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, kh6.M0(2131747529, null), false, g83Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: be8
                        public final /* synthetic */ de8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            g83 g83Var16 = g83Var11;
                            String str7 = p;
                            de8 de8Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    ie8 ie8Var2 = de8Var2.x;
                                    xi7.s1(ie8Var2.c2).Z3.edit().putBoolean("stories_" + str7, false).apply();
                                    cx7.n(ie8Var2.c2).c0(ie8Var2.b1, 0L, true);
                                    e41 V = new m41(ie8Var2.C0, g83Var16).V(Arrays.asList(tLObject2), bm.V2(kh6.a0("NotificationsStoryMutedHint", null, 2131747528, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    de8 de8Var3 = ie8Var2.T0;
                                    if (de8Var3 != null) {
                                        de8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    ie8 ie8Var3 = de8Var2.x;
                                    xi7.s1(ie8Var3.c2).Z3.edit().putBoolean("stories_" + str7, true).apply();
                                    cx7.n(ie8Var3.c2).c0(ie8Var3.b1, 0L, true);
                                    e41 V2 = new m41(ie8Var3.C0, g83Var16).V(Arrays.asList(tLObject2), bm.V2(kh6.a0("NotificationsStoryUnmutedHint", null, 2131747525, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    de8 de8Var4 = ie8Var3.T0;
                                    if (de8Var4 != null) {
                                        de8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    g83Var8 = g83Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    chat2 = M03;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, kh6.M0(2131747526, null), false, g83Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: be8
                        public final /* synthetic */ de8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            g83 g83Var16 = g83Var11;
                            String str7 = p;
                            de8 de8Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    ie8 ie8Var2 = de8Var2.x;
                                    xi7.s1(ie8Var2.c2).Z3.edit().putBoolean("stories_" + str7, false).apply();
                                    cx7.n(ie8Var2.c2).c0(ie8Var2.b1, 0L, true);
                                    e41 V = new m41(ie8Var2.C0, g83Var16).V(Arrays.asList(tLObject2), bm.V2(kh6.a0("NotificationsStoryMutedHint", null, 2131747528, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    de8 de8Var3 = ie8Var2.T0;
                                    if (de8Var3 != null) {
                                        de8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    ie8 ie8Var3 = de8Var2.x;
                                    xi7.s1(ie8Var3.c2).Z3.edit().putBoolean("stories_" + str7, true).apply();
                                    cx7.n(ie8Var3.c2).c0(ie8Var3.b1, 0L, true);
                                    e41 V2 = new m41(ie8Var3.C0, g83Var16).V(Arrays.asList(tLObject2), bm.V2(kh6.a0("NotificationsStoryUnmutedHint", null, 2131747525, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    de8 de8Var4 = ie8Var3.T0;
                                    if (de8Var4 != null) {
                                        de8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    g83Var8 = g83Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                dy6.d0(ie8Var.c2).P0(true);
                boolean z11 = (user2 == null || user2.contact || !dy6.d0(ie8Var.c2).I(ie8Var.b1)) ? z : true;
                if (ie8Var.b1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || we2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    de8Var = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, kh6.M0(2131744338, null), false, g83Var8).setOnClickListener(new yd8(de8Var, (byte) 3));
                } else {
                    de8Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, kh6.M0(2131743502, null), false, g83Var8).setOnClickListener(new yd8(de8Var, b2));
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, kh6.M0(2131754138, null), false, g83Var8).setOnClickListener(new yd8(de8Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (he8Var2.f) {
                g83Var9 = g83Var8;
                final byte b8 = 1;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, kh6.M0(2131746888, null), false, g83Var8).setOnClickListener(new View.OnClickListener(de8Var) { // from class: zd8
                    public final /* synthetic */ de8 b;

                    {
                        this.b = de8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        zkb zkbVar2 = zkbVar;
                        de8 de8Var2 = this.b;
                        switch (b62) {
                            case 0:
                                de8 de8Var3 = de8Var2.x.T0;
                                if (de8Var3 != null) {
                                    de8Var3.a();
                                }
                                zkbVar2.S();
                                break;
                            default:
                                de8 de8Var4 = de8Var2.x.T0;
                                if (de8Var4 != null) {
                                    de8Var4.a();
                                }
                                zkbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                g83Var9 = g83Var8;
            }
            if (xi7.s1(ie8Var.c2).N3() || !he8Var2.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = xi7.s1(ie8Var.c2).T3;
                int i15 = 2131744096;
                if (njc.h(ie8Var.c2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i15 = 2131744099;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M05 = kh6.M0(i15, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M05, false, g83Var10).setOnClickListener(new x6(b2, ie8Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = ie8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    xc8 xc8Var = new xc8(ie8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = bm.M(24.0f);
                    int M2 = bm.M(24.0f);
                    xc8Var.e = M;
                    xc8Var.f = M2;
                    int M3 = bm.M(1.0f);
                    int i16 = -bm.M(2.0f);
                    xc8Var.s = M3;
                    xc8Var.w = i16;
                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, kh6.M0(2131744096, null), false, g83Var10);
                    c8.setOnClickListener(new qc8(ie8Var, (byte) 11));
                    c8.setIcon(xc8Var);
                }
            }
            if (ie8Var.C2 || !ie8Var.s2 || he8Var2.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                g83Var5 = g83Var9;
            } else {
                if (njc.h(ie8Var.c2).p()) {
                    g83Var5 = g83Var9;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, kh6.M0(2131745593, null), false, g83Var5).setOnClickListener(new yd8(de8Var, (byte) 6));
                } else {
                    g83Var5 = g83Var9;
                    if (!xi7.s1(ie8Var.c2).N3()) {
                        Drawable drawable2 = context3.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        xc8 xc8Var2 = new xc8(context3.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, kh6.M0(2131745593, null), false, g83Var5);
                        c9.setIcon(xc8Var2);
                        c9.setOnClickListener(new n15(de8Var, c9, zkbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!xi7.s1(ie8Var.c2).N3() && !ie8Var.d1) {
                ie8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (ie8Var.u2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, kh6.M0(2131751720, null), false, g83Var5).setOnClickListener(new yd8(de8Var, (byte) 7));
            }
            if (ie8Var.u2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, kh6.M0(2131752956, null), false, g83Var5).setOnClickListener(new yd8(de8Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem10 = he8Var2.a;
            if (storyItem10 != null) {
                if (storyItem10.translated && TextUtils.equals(storyItem10.translatedLng, dcc.C0())) {
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, kh6.M0(2131749042, null), false, g83Var5).setOnClickListener(new yd8(de8Var, (byte) 9));
                } else {
                    ndc ndcVar = xi7.s1(ie8Var.c2).l4;
                    TL_stories.StoryItem storyItem11 = he8Var2.a;
                    ndcVar.getClass();
                    if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !dy3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, dcc.C0())) || ((str4 = storyItem11.detectedLng) != null && !ndcVar.w(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, kh6.M0(2131743544, null), false, g83Var5).setOnClickListener(new yd8(de8Var, (byte) 10));
                        de8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, he8Var2.a);
                        if (!ie8Var.C2 && !bkc.C(ie8Var.b1) && !ie8Var.u0()) {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, kh6.M0(2131745894, null), false, g83Var5).setOnClickListener(new ae8(de8Var, zkbVar, g83Var5));
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        he8Var = he8Var2;
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            de8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, he8Var2.a);
            if (!ie8Var.C2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, kh6.M0(2131745894, null), false, g83Var5).setOnClickListener(new ae8(de8Var, zkbVar, g83Var5));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            he8Var = he8Var2;
        }
        b = 1;
        arrayList = null;
        if (he8Var != null) {
        }
        if (he8Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r22 == 0) {
        }
        g83 g83Var152 = g83Var6;
        l8 l8Var32 = new l8(nwb.H8, g83Var152, context);
        l8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var32, k1f.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = he8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        hgb hgbVar2 = new hgb(de8Var.r, ie8Var.c2, tLObject, he8Var.a, r22, arrayList2, g83Var152);
        hgbVar2.setOnClickListener(new ix5(de8Var, hgbVar2, (byte) 22));
        hgbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(hgbVar2, k1f.o(-1, -2));
    }

    @Override // h9
    public final void k() {
        if (!this.c && !this.w[0]) {
            bm.f3(new td8(this, (byte) 3));
        }
        ie8 ie8Var = this.x;
        ie8Var.T0 = null;
        ie8Var.S0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        he8 he8Var;
        boolean z2 = this.f;
        ie8 ie8Var = this.x;
        if (!z2 || ((he8Var = ie8Var.o1) != null && he8Var.b != null)) {
            ie8Var.c3 = null;
            ie8Var.d3 = null;
            return;
        }
        Context context = ie8Var.getContext();
        hr8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final kt4 kt4Var = new kt4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 16);
        j37 j37Var = new j37((byte) 22);
        c8[] c8VarArr = new c8[5];
        j37Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        j37Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, kh6.M0(2131753741, null), false, null);
        c.setOnClickListener(new f80(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(bm.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (kh6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        j37Var.c = x7Var;
        x7Var.setMinimumWidth(bm.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new ka2(kt4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, k1f.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(bm.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (kh6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = bm.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, kh6.M0(2131744853, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: dj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                kt4 kt4Var2 = kt4Var;
                switch (b3) {
                    case 0:
                        kt4Var2.H(true, true, 0.2f);
                        break;
                    case 1:
                        kt4Var2.H(true, true, 0.5f);
                        break;
                    case 2:
                        kt4Var2.H(true, true, 1.0f);
                        break;
                    case 3:
                        kt4Var2.H(true, true, 1.5f);
                        break;
                    default:
                        kt4Var2.H(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, kh6.M0(2131744856, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: dj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                kt4 kt4Var2 = kt4Var;
                switch (b32) {
                    case 0:
                        kt4Var2.H(true, true, 0.2f);
                        break;
                    case 1:
                        kt4Var2.H(true, true, 0.5f);
                        break;
                    case 2:
                        kt4Var2.H(true, true, 1.0f);
                        break;
                    case 3:
                        kt4Var2.H(true, true, 1.5f);
                        break;
                    default:
                        kt4Var2.H(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, kh6.M0(2131744857, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: dj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                kt4 kt4Var2 = kt4Var;
                switch (b32) {
                    case 0:
                        kt4Var2.H(true, true, 0.2f);
                        break;
                    case 1:
                        kt4Var2.H(true, true, 0.5f);
                        break;
                    case 2:
                        kt4Var2.H(true, true, 1.0f);
                        break;
                    case 3:
                        kt4Var2.H(true, true, 1.5f);
                        break;
                    default:
                        kt4Var2.H(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, kh6.M0(2131744860, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: dj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                kt4 kt4Var2 = kt4Var;
                switch (b32) {
                    case 0:
                        kt4Var2.H(true, true, 0.2f);
                        break;
                    case 1:
                        kt4Var2.H(true, true, 0.5f);
                        break;
                    case 2:
                        kt4Var2.H(true, true, 1.0f);
                        break;
                    case 3:
                        kt4Var2.H(true, true, 1.5f);
                        break;
                    default:
                        kt4Var2.H(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, kh6.M0(2131744854, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: dj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                kt4 kt4Var2 = kt4Var;
                switch (b32) {
                    case 0:
                        kt4Var2.H(true, true, 0.2f);
                        break;
                    case 1:
                        kt4Var2.H(true, true, 0.5f);
                        break;
                    case 2:
                        kt4Var2.H(true, true, 1.0f);
                        break;
                    case 3:
                        kt4Var2.H(true, true, 1.5f);
                        break;
                    default:
                        kt4Var2.H(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        ie8Var.c3 = j37Var;
        j37Var.E0(true, zkb.B1);
        Context context2 = ie8Var.getContext();
        g83 g83Var = this.d;
        c8 c8Var = new c8(0, g83Var, context2, false, false);
        ie8Var.d3 = c8Var;
        c8Var.k(kh6.M0(2131744861, null), R.drawable.msg_speed, null);
        ie8Var.a1(true);
        ie8Var.d3.setMinimumWidth(bm.M(196.0f));
        ie8Var.d3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ie8Var.d3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ie8Var.d3.getLayoutParams();
        if (kh6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = bm.M(48.0f);
        ie8Var.d3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) ie8Var.c3.b);
        c8 c8Var2 = ie8Var.d3;
        c8Var2.Q = new xd8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new yd8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(nwb.H8, g83Var, ie8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, k1f.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        ie8 ie8Var = this.x;
        if (!ie8Var.d1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = xi7.s1(ie8Var.c2).M0(Long.valueOf(-ie8Var.b1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = xi7.s1(ie8Var.c2).N0(M0.id);
        if (N0 == null) {
            N0 = ml7.a0(ie8Var.c2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, kh6.M0(2131743127, null), false, this.d).setOnClickListener(new wg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 14));
    }
}
