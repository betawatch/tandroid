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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sl8 extends i9 {
    public boolean c;
    public final /* synthetic */ y93 d;
    public final /* synthetic */ kub e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ vl8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ xl8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl8(xl8 xl8Var, Context context, y93 y93Var, y93 y93Var2, kub kubVar, boolean z, boolean z2, boolean z3, Context context2, vl8 vl8Var, boolean[] zArr) {
        super(context, y93Var, true);
        this.x = xl8Var;
        this.d = y93Var2;
        this.e = kubVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = vl8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:260:0x0155, code lost:
    
        if (r14.stories_hidden != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0143, code lost:
    
        if (r8.stories_hidden != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0157, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x091f, code lost:
    
        if (r2.bot_can_edit != false) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x094a, code lost:
    
        if (r2.delete_stories != false) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0954, code lost:
    
        if (r0.delete_stories != false) goto L339;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0b46  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x042e  */
    /* JADX WARN: Type inference failed for: r1v198, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v4 */
    @Override // i9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        Context context;
        TL_stories.StoryItem storyItem;
        y93 y93Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        y93 y93Var2;
        y93 y93Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final sl8 sl8Var;
        y93 y93Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        y93 y93Var5;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        byte b;
        wl6 wl6Var;
        TLRPC.GroupCall groupCall;
        wl6 wl6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r24;
        ArrayList arrayList2;
        TLObject tLObject;
        aqb aqbVar;
        cn[] cnVarArr;
        int i4;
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
        String str4;
        kub kubVar;
        y93 y93Var6;
        final kub kubVar2;
        int i5;
        int i6;
        int i7;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        TL_stories.StoryItem storyItem4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str5;
        int i8;
        TLRPC.User user2;
        long j;
        TLRPC.Chat chat2;
        boolean z;
        boolean z2;
        boolean z3;
        xl8 xl8Var = this.x;
        y93 y93Var7 = xl8Var.f0;
        wl8 wl8Var = xl8Var.s1;
        boolean z4 = this.h;
        Context context2 = this.r;
        final kub kubVar3 = this.e;
        y93 y93Var8 = this.d;
        if (z4 || wl8Var.b != null) {
            context = context2;
            TL_stories.StoryItem storyItem5 = wl8Var.a;
            if (wl8Var.b != null) {
                storyItem = storyItem5;
                y93Var = y93Var8;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, on6.M0(2131752564, null), false, y93Var8).setOnClickListener(new nl8(this, (byte) 0));
            } else {
                storyItem = storyItem5;
                y93Var = y93Var8;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if ((xl8Var.g1 || xl8Var.w1.g(xl8Var.f1)) && !wl8Var.f && (storyItem2 = wl8Var.a) != null) {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                y56 y56Var = new y56(actionBarPopupWindow$ActionBarPopupWindowLayout2, y93Var);
                y56Var.b(R.drawable.ic_ab_back, on6.M0(2131753742, null), new b03(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                y56Var.k();
                knb A = xl8Var.getStoriesController().A(xl8Var.f1, true);
                knb A2 = xl8Var.w1.A(xl8Var.f1, false);
                y93 y93Var9 = y93Var;
                y93Var = y93Var9;
                y56.e(y56Var, A, hashSet, A2 != null && A2.a(), new yf8(this, y93Var, storyItem2, (byte) 7), new hw0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) y93Var9, (byte) 16));
                int b2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(y56Var.I);
                c8 c8Var = new c8(0, y93Var, xl8Var.getContext(), false, false);
                xl8Var.i3 = c8Var;
                c8Var.k(on6.M0(2131744329, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = xl8Var.i3;
                c8Var2.T = new ml8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b2, (byte) 1);
                c8Var2.setOnClickListener(new nl8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(xl8Var.i3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(j6c.B8, y93Var, xl8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, zdf.o(-1, 8));
            }
            byte b3 = 13;
            if (xl8Var.g1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i9 = xl8Var.g2;
                srb srbVar = isEmpty ? new srb(3, i9, new ArrayList()) : new srb(i9, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                y93Var2 = y93Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, on6.M0(2131742297, null), false, y93Var2);
                c.setSubtext(srbVar.toString());
                c.setOnClickListener(new i65(this, srbVar, storyItem, b3));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                y93Var2 = y93Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (xl8Var.g1 || this.f) {
                l8 l8Var2 = new l8(j6c.B8, y93Var2, xl8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, zdf.o(-1, 8));
            }
            if (!xl8Var.G2 && !wl8Var.f && ((xl8Var.u0() || ep7.s1(xl8Var.g2).l5()) && this.n)) {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, on6.M0(xl8Var.u0() ? 2131751247 : 2131751179, null), false, y93Var2);
                xl8Var.W0 = c2;
                y93 y93Var10 = y93Var2;
                y93Var2 = y93Var10;
                c2.setOnClickListener(new ii(this, y93Var10, this.r, kubVar3, this.s, (byte) 12));
                if (xl8Var.w1.L(xl8Var.f1) && wl8Var.e && !hwa.b()) {
                    xl8Var.W0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem6 = wl8Var.a;
            if (storyItem6 == null || !wl8Var.e || wl8Var.f || !(storyItem6.pinned || xl8Var.v0())) {
                y93Var3 = y93Var2;
            } else {
                y93Var3 = y93Var2;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, on6.M0(2131744195, null), false, y93Var2).setOnClickListener(new ii(this, this.r, storyItem, kubVar3, this.s, (byte) 13));
            }
            if ((xl8Var.g1 || (xl8Var.h1 && ep7.s1(xl8Var.g2).O1().g(storyItem.dialogId))) && !wl8Var.f) {
                boolean z5 = storyItem.pinned;
                boolean z6 = !z5;
                if (xl8Var.g1) {
                    if (z5) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745513;
                        str = null;
                    }
                    M0 = on6.M0(i, str);
                } else {
                    M0 = on6.M0(!z5 ? 2131745514 : 2131745918, null);
                }
                y93 y93Var11 = y93Var3;
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z5 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, y93Var11);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                fb3 fb3Var = new fb3(this, storyItem, z6, y93Var11, (byte) 5);
                sl8Var = this;
                y93Var4 = y93Var11;
                c3.setOnClickListener(fb3Var);
            } else {
                sl8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                y93Var4 = y93Var3;
            }
            sl8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (xl8Var.G2 || wl8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                y93Var5 = y93Var4;
            } else {
                if (wl8Var.e) {
                    i3 = 2131745512;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745543;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                y93Var5 = y93Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, on6.M0(i3, str3), false, y93Var5).setOnClickListener(new nl8(sl8Var, (byte) 11));
            }
            if (!ep7.s1(xl8Var.g2).N3() && !wl8Var.f && !xl8Var.h1) {
                xl8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (xl8Var.h1 && xl8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, on6.M0(2131751721, null), false, y93Var5).setOnClickListener(new nl8(sl8Var, (byte) 12));
            }
            if (xl8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, on6.M0(2131752957, null), false, y93Var5).setOnClickListener(new nl8(sl8Var, b3));
            }
            TL_stories.StoryItem storyItem7 = wl8Var.a;
            if (storyItem7 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem7.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (wl6Var2 = wl6.Q) != null && wl6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    wl6 wl6Var3 = wl6.Q;
                    boolean z7 = wl6Var3 != null && wl6Var3.r();
                    if (z7) {
                        str2 = null;
                        M02 = on6.M0(2131743371, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = on6.M0(2131747989, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, y93Var5).setOnClickListener(new x6((byte) 6, sl8Var, z7));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, on6.M0(2131754747, str2), false, y93Var5).setOnClickListener(new nl8(sl8Var, (byte) 14));
                }
            }
            if (wl8Var.f) {
                final byte b4 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, on6.M0(2131746828, null), false, y93Var5).setOnClickListener(new View.OnClickListener(sl8Var) { // from class: ol8
                    public final /* synthetic */ sl8 b;

                    {
                        this.b = sl8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b5 = b4;
                        kub kubVar4 = kubVar3;
                        sl8 sl8Var2 = this.b;
                        switch (b5) {
                            case 0:
                                sl8 sl8Var3 = sl8Var2.x.X0;
                                if (sl8Var3 != null) {
                                    sl8Var3.a();
                                }
                                kubVar4.S();
                                break;
                            default:
                                sl8 sl8Var4 = sl8Var2.x.X0;
                                if (sl8Var4 != null) {
                                    sl8Var4.a();
                                }
                                kubVar4.S();
                                break;
                        }
                    }
                });
            }
            if (wl8Var.f && (xl8Var.f1 == ztc.h(xl8Var.g2).e() || dg2.w(14, ep7.s1(xl8Var.g2).M0(Long.valueOf(-xl8Var.f1))) || ((wl6Var = kubVar3.E0) != null && wl8Var.i(wl6Var.j()) && (groupCall = kubVar3.E0.s) != null && groupCall.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, on6.M0(2131748472, null), false, y93Var5).setOnClickListener(new pl8(sl8Var, y93Var5, kubVar3, (byte) 0));
            }
            if (wl8Var.f) {
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, on6.M0(2131748502, null), false, y93Var5);
                int i10 = j6c.k7;
                c4.i(0.12f, i10);
                c4.d(y93Var5.i(i10), y93Var5.i(i10));
                c4.setOnClickListener(new pl8(sl8Var, y93Var5, kubVar3, (byte) 1));
            }
            if (!wl8Var.f) {
                if (!xl8Var.g1) {
                    vnb O1 = ep7.s1(xl8Var.g2).O1();
                    TL_stories.StoryItem storyItem8 = wl8Var.a;
                    int i11 = O1.a;
                    if (storyItem8 != null) {
                        if (storyItem8.dialogId != ztc.h(i11).e()) {
                            if (storyItem8.dialogId > 0) {
                                TLRPC.User X1 = ep7.s1(i11).X1(Long.valueOf(storyItem8.dialogId));
                                if (X1 != null) {
                                    if (X1.bot) {
                                    }
                                }
                            }
                            if (storyItem8.dialogId < 0) {
                                TLRPC.Chat M04 = ep7.s1(i11).M0(Long.valueOf(-storyItem8.dialogId));
                                if (M04 != null) {
                                    if (!M04.creator) {
                                        boolean z8 = storyItem8.out;
                                        if (z8) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = M04.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z8) {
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
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, on6.M0(2131751557, null), false, y93Var5);
                int i12 = j6c.k7;
                c5.i(0.12f, i12);
                c5.d(y93Var5.i(i12), y93Var5.i(i12));
                b = 1;
                c5.setOnClickListener(new nl8(sl8Var, b));
                r24 = (wl8Var != null || (storyItem3 = wl8Var.a) == null || (messageMedia = storyItem3.media) == null || (!ug7.a3(messageMedia.document) && ((photo = wl8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (wl8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem9 = wl8Var.a;
                    if (storyItem9 != null && storyItem9.media_areas != null) {
                        for (int i13 = 0; i13 < wl8Var.a.media_areas.size(); i13++) {
                            TL_stories.MediaArea mediaArea2 = wl8Var.a.media_areas.get(i13);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = rm.e(xl8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (j12 = ug7.j1(e)) != null && !hashSet2.contains(Long.valueOf(j12.id))) {
                                        hashSet2.add(Long.valueOf(j12.id));
                                        arrayList4.add(j12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem10 = wl8Var.a;
                    if (storyItem10 == null || (arrayList3 = storyItem10.entities) == null || arrayList3.isEmpty()) {
                        unb unbVar = wl8Var.b;
                        if (unbVar != null && (aqbVar = unbVar.c) != null) {
                            if (aqbVar.T0 != null) {
                                for (int i14 = 0; i14 < wl8Var.b.c.T0.size(); i14++) {
                                    zxc zxcVar = (zxc) wl8Var.b.c.T0.get(i14);
                                    if (zxcVar.a == 4 && (mediaArea = zxcVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = rm.e(xl8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (j1 = ug7.j1(e2)) != null && !hashSet2.contains(Long.valueOf(j1.id))) {
                                                hashSet2.add(Long.valueOf(j1.id));
                                                arrayList4.add(j1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = wl8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (cnVarArr = (cn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), cn.class)) != null) {
                                int i15 = 0;
                                while (i15 < cnVarArr.length) {
                                    cn cnVar = cnVarArr[i15];
                                    TLRPC.Document document = cnVar.document;
                                    if (document == null) {
                                        i4 = i15;
                                        document = rm.e(xl8Var.g2, cnVar.documentId);
                                    } else {
                                        i4 = i15;
                                    }
                                    if (document != null) {
                                        TLRPC.InputStickerSet j13 = ug7.j1(document);
                                        if (!hashSet2.contains(Long.valueOf(j13.id))) {
                                            hashSet2.add(Long.valueOf(j13.id));
                                            arrayList4.add(j13);
                                        }
                                    }
                                    i15 = i4 + 1;
                                }
                            }
                        }
                    } else {
                        for (int i16 = 0; i16 < wl8Var.a.entities.size(); i16++) {
                            TLRPC.MessageEntity messageEntity = wl8Var.a.entities.get(i16);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = rm.e(xl8Var.g2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet j14 = ug7.j1(document2);
                                    if (!hashSet2.contains(Long.valueOf(j14.id))) {
                                        hashSet2.add(Long.valueOf(j14.id));
                                        arrayList4.add(j14);
                                    }
                                }
                            }
                        }
                    }
                    arrayList2 = arrayList4;
                } else {
                    arrayList2 = arrayList;
                }
                byte b5 = (arrayList2 != null || arrayList2.isEmpty()) ? (byte) 0 : b;
                if (r24 == 0 || b5 != 0) {
                    l8 l8Var3 = new l8(j6c.B8, y93Var5, context);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, zdf.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = wl8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    spb spbVar = new spb(sl8Var.r, xl8Var.g2, tLObject, wl8Var.a, r24, arrayList2, y93Var5);
                    spbVar.setOnClickListener(new k36(sl8Var, spbVar, (byte) 22));
                    spbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(spbVar, zdf.o(-1, -2));
                }
                return;
            }
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = t38.p(xl8Var.f1, 0L, false);
            boolean k0 = NotificationsCustomSettingsActivity.k0(xl8Var.g2, xl8Var.f1);
            final y93 y93Var12 = y93Var8;
            long j2 = xl8Var.f1;
            int i17 = xl8Var.g2;
            if (j2 > 0) {
                ?? X12 = ep7.s1(i17).X1(Long.valueOf(xl8Var.f1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = ep7.s1(i17).M0(Long.valueOf(-xl8Var.f1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : muc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str6 = trim;
            byte b6 = 5;
            if (muc.C(xl8Var.f1) || xl8Var.u0()) {
                sl8Var = this;
                str4 = null;
                kubVar = kubVar3;
            } else {
                if (k0) {
                    j = 0;
                    kubVar = kubVar3;
                    c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, on6.M0(2131747469, null), false, y93Var12);
                    final byte b7 = 0;
                    user2 = user;
                    final TLRPC.Chat chat3 = chat;
                    z = false;
                    str4 = null;
                    chat2 = M03;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: ql8
                        public final /* synthetic */ sl8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b8 = b7;
                            String str7 = str6;
                            TLObject tLObject2 = chat3;
                            y93 y93Var13 = y93Var12;
                            String str8 = p;
                            sl8 sl8Var2 = this.b;
                            switch (b8) {
                                case 0:
                                    xl8 xl8Var2 = sl8Var2.x;
                                    ep7.s1(xl8Var2.g2).c4.edit().putBoolean("stories_" + str8, false).apply();
                                    t38.n(xl8Var2.g2).c0(xl8Var2.f1, 0L, true);
                                    w41 V = new d51(xl8Var2.G0, y93Var13).V(Arrays.asList(tLObject2), cm.V2(on6.a0("NotificationsStoryMutedHint", null, 2131747468, str7)), null, null);
                                    V.a = 2;
                                    V.j();
                                    sl8 sl8Var3 = xl8Var2.X0;
                                    if (sl8Var3 != null) {
                                        sl8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    xl8 xl8Var3 = sl8Var2.x;
                                    ep7.s1(xl8Var3.g2).c4.edit().putBoolean("stories_" + str8, true).apply();
                                    t38.n(xl8Var3.g2).c0(xl8Var3.f1, 0L, true);
                                    w41 V2 = new d51(xl8Var3.G0, y93Var13).V(Arrays.asList(tLObject2), cm.V2(on6.a0("NotificationsStoryUnmutedHint", null, 2131747465, str7)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    sl8 sl8Var4 = xl8Var3.X0;
                                    if (sl8Var4 != null) {
                                        sl8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    y93Var12 = y93Var12;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    user2 = user;
                    str4 = null;
                    j = 0;
                    kubVar = kubVar3;
                    final TLRPC.Chat chat4 = chat;
                    chat2 = M03;
                    z = false;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, on6.M0(2131747466, null), false, y93Var12);
                    final byte b8 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: ql8
                        public final /* synthetic */ sl8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b82 = b8;
                            String str7 = str6;
                            TLObject tLObject2 = chat4;
                            y93 y93Var13 = y93Var12;
                            String str8 = p;
                            sl8 sl8Var2 = this.b;
                            switch (b82) {
                                case 0:
                                    xl8 xl8Var2 = sl8Var2.x;
                                    ep7.s1(xl8Var2.g2).c4.edit().putBoolean("stories_" + str8, false).apply();
                                    t38.n(xl8Var2.g2).c0(xl8Var2.f1, 0L, true);
                                    w41 V = new d51(xl8Var2.G0, y93Var13).V(Arrays.asList(tLObject2), cm.V2(on6.a0("NotificationsStoryMutedHint", null, 2131747468, str7)), null, null);
                                    V.a = 2;
                                    V.j();
                                    sl8 sl8Var3 = xl8Var2.X0;
                                    if (sl8Var3 != null) {
                                        sl8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    xl8 xl8Var3 = sl8Var2.x;
                                    ep7.s1(xl8Var3.g2).c4.edit().putBoolean("stories_" + str8, true).apply();
                                    t38.n(xl8Var3.g2).c0(xl8Var3.f1, 0L, true);
                                    w41 V2 = new d51(xl8Var3.G0, y93Var13).V(Arrays.asList(tLObject2), cm.V2(on6.a0("NotificationsStoryUnmutedHint", null, 2131747465, str7)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    sl8 sl8Var4 = xl8Var3.X0;
                                    if (sl8Var4 != null) {
                                        sl8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    y93Var12 = y93Var12;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                l47.d0(xl8Var.g2).P0(true);
                boolean z9 = (user2 == null || user2.contact || !l47.d0(xl8Var.g2).I(xl8Var.f1)) ? z : true;
                if (xl8Var.f1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    z2 = (chat2 == null || dg2.r0(chat2)) ? z : true;
                    if (chat2 != null) {
                    }
                    z3 = z;
                }
                if (z9) {
                    sl8Var = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, on6.M0(2131744272, str4), false, y93Var12).setOnClickListener(new nl8(sl8Var, (byte) 3));
                } else {
                    sl8Var = this;
                    if (z2) {
                        if (z3) {
                            b6 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, on6.M0(2131743436, str4), false, y93Var12).setOnClickListener(new nl8(sl8Var, b6));
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, on6.M0(2131754138, str4), false, y93Var12).setOnClickListener(new nl8(sl8Var, (byte) 4));
                        }
                    }
                }
                b6 = 5;
            }
            if (wl8Var.f) {
                y93Var6 = y93Var12;
                kubVar2 = kubVar;
                final byte b9 = 1;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, on6.M0(2131746828, str4), false, y93Var12).setOnClickListener(new View.OnClickListener(sl8Var) { // from class: ol8
                    public final /* synthetic */ sl8 b;

                    {
                        this.b = sl8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        kub kubVar4 = kubVar2;
                        sl8 sl8Var2 = this.b;
                        switch (b52) {
                            case 0:
                                sl8 sl8Var3 = sl8Var2.x.X0;
                                if (sl8Var3 != null) {
                                    sl8Var3.a();
                                }
                                kubVar4.S();
                                break;
                            default:
                                sl8 sl8Var4 = sl8Var2.x.X0;
                                if (sl8Var4 != null) {
                                    sl8Var4.a();
                                }
                                kubVar4.S();
                                break;
                        }
                    }
                });
            } else {
                y93Var6 = y93Var12;
                kubVar2 = kubVar;
            }
            if (ep7.s1(xl8Var.g2).N3() || !wl8Var.e) {
                i5 = -16777216;
                i6 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z10 = ep7.s1(xl8Var.g2).W3;
                int i18 = 2131744030;
                if (ztc.h(xl8Var.g2).p()) {
                    if (z10) {
                        i8 = R.drawable.menu_quality_sd;
                        i18 = 2131744033;
                    } else {
                        i8 = R.drawable.menu_quality_hd;
                    }
                    String M05 = on6.M0(i18, str4);
                    i6 = R.drawable.msg_gallery_locked2;
                    i5 = -16777216;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i8, M05, false, y93Var7).setOnClickListener(new x6(b6, xl8Var, z10));
                } else {
                    i5 = -16777216;
                    i6 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = xl8Var.getContext().getDrawable(i6);
                    i7 = -1;
                    drawable.setColorFilter(new PorterDuffColorFilter(lq2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    nk8 nk8Var = new nk8(xl8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = cm.M(24.0f);
                    int M2 = cm.M(24.0f);
                    nk8Var.e = M;
                    nk8Var.f = M2;
                    int M3 = cm.M(1.0f);
                    int i19 = -cm.M(2.0f);
                    nk8Var.s = M3;
                    nk8Var.w = i19;
                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, on6.M0(2131744030, null), false, y93Var7);
                    c8.setOnClickListener(new ek8(xl8Var, (byte) 11));
                    c8.setIcon(nk8Var);
                    if (xl8Var.G2 && xl8Var.w2 && !wl8Var.f) {
                        if (ztc.h(xl8Var.g2).p()) {
                            y93Var5 = y93Var6;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, on6.M0(2131745533, null), false, y93Var5).setOnClickListener(new nl8(sl8Var, (byte) 6));
                        } else {
                            y93Var5 = y93Var6;
                            if (!ep7.s1(xl8Var.g2).N3()) {
                                context = context2;
                                Drawable drawable2 = context.getDrawable(i6);
                                drawable2.setColorFilter(new PorterDuffColorFilter(lq2.f(0.5f, i7, i5), PorterDuff.Mode.MULTIPLY));
                                nk8 nk8Var2 = new nk8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, on6.M0(2131745533, null), false, y93Var5);
                                c9.setIcon(nk8Var2);
                                c9.setOnClickListener(new i65(sl8Var, c9, kubVar2, (byte) 14));
                            }
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        context = context2;
                    } else {
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        context = context2;
                        y93Var5 = y93Var6;
                    }
                    if (!ep7.s1(xl8Var.g2).N3() && !xl8Var.h1) {
                        xl8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
                    }
                    if (xl8Var.y2) {
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, on6.M0(2131751721, null), false, y93Var5).setOnClickListener(new nl8(sl8Var, (byte) 7));
                    }
                    if (xl8Var.y2) {
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, on6.M0(2131752957, null), false, y93Var5).setOnClickListener(new nl8(sl8Var, (byte) 8));
                    }
                    storyItem4 = wl8Var.a;
                    if (storyItem4 != null) {
                        if (storyItem4.translated && TextUtils.equals(storyItem4.translatedLng, rmc.C0())) {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, on6.M0(2131748989, null), false, y93Var5).setOnClickListener(new nl8(sl8Var, (byte) 9));
                        } else {
                            boc bocVar = ep7.s1(xl8Var.g2).o4;
                            TL_stories.StoryItem storyItem11 = wl8Var.a;
                            bocVar.getClass();
                            if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !m14.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, rmc.C0())) || ((str5 = storyItem11.detectedLng) != null && !bocVar.w(str5)))) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, on6.M0(2131743478, null), false, y93Var5).setOnClickListener(new nl8(sl8Var, (byte) 10));
                                sl8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, wl8Var.a);
                                if (!xl8Var.G2 && !muc.C(xl8Var.f1) && !xl8Var.u0()) {
                                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, on6.M0(2131745834, null), false, y93Var5).setOnClickListener(new pl8(sl8Var, kubVar2, y93Var5));
                                }
                            }
                        }
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    sl8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, wl8Var.a);
                    if (!xl8Var.G2) {
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, on6.M0(2131745834, null), false, y93Var5).setOnClickListener(new pl8(sl8Var, kubVar2, y93Var5));
                    }
                }
            }
            i7 = -1;
            if (xl8Var.G2) {
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            context = context2;
            y93Var5 = y93Var6;
            if (!ep7.s1(xl8Var.g2).N3()) {
                xl8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (xl8Var.y2) {
            }
            if (xl8Var.y2) {
            }
            storyItem4 = wl8Var.a;
            if (storyItem4 != null) {
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            sl8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, wl8Var.a);
            if (!xl8Var.G2) {
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        arrayList = null;
        b = 1;
        if (wl8Var != null) {
        }
        if (wl8Var == null) {
        }
        if (arrayList2 != null) {
        }
        if (r24 == 0) {
        }
        l8 l8Var32 = new l8(j6c.B8, y93Var5, context);
        l8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var32, zdf.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = wl8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        spb spbVar2 = new spb(sl8Var.r, xl8Var.g2, tLObject, wl8Var.a, r24, arrayList2, y93Var5);
        spbVar2.setOnClickListener(new k36(sl8Var, spbVar2, (byte) 22));
        spbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(spbVar2, zdf.o(-1, -2));
    }

    @Override // i9
    public final void k() {
        if (!this.c && !this.w[0]) {
            cm.f3(new jl8(this, (byte) 3));
        }
        xl8 xl8Var = this.x;
        xl8Var.X0 = null;
        xl8Var.W0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        wl8 wl8Var;
        boolean z2 = this.f;
        xl8 xl8Var = this.x;
        if (!z2 || ((wl8Var = xl8Var.s1) != null && wl8Var.b != null)) {
            xl8Var.g3 = null;
            xl8Var.h3 = null;
            return;
        }
        Context context = xl8Var.getContext();
        uy8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final lu4 lu4Var = new lu4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 19);
        p97 p97Var = new p97((byte) 25);
        c8[] c8VarArr = new c8[5];
        p97Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        p97Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, on6.M0(2131753742, null), false, null);
        c.setOnClickListener(new r80(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(cm.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (on6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cm.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        p97Var.c = x7Var;
        x7Var.setMinimumWidth(cm.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new ob2(lu4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, zdf.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(cm.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (on6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = cm.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, on6.M0(2131744787, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: sk2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                lu4 lu4Var2 = lu4Var;
                switch (b3) {
                    case 0:
                        lu4Var2.T(true, true, 0.2f);
                        break;
                    case 1:
                        lu4Var2.T(true, true, 0.5f);
                        break;
                    case 2:
                        lu4Var2.T(true, true, 1.0f);
                        break;
                    case 3:
                        lu4Var2.T(true, true, 1.5f);
                        break;
                    default:
                        lu4Var2.T(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, on6.M0(2131744790, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: sk2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                lu4 lu4Var2 = lu4Var;
                switch (b32) {
                    case 0:
                        lu4Var2.T(true, true, 0.2f);
                        break;
                    case 1:
                        lu4Var2.T(true, true, 0.5f);
                        break;
                    case 2:
                        lu4Var2.T(true, true, 1.0f);
                        break;
                    case 3:
                        lu4Var2.T(true, true, 1.5f);
                        break;
                    default:
                        lu4Var2.T(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, on6.M0(2131744791, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: sk2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                lu4 lu4Var2 = lu4Var;
                switch (b32) {
                    case 0:
                        lu4Var2.T(true, true, 0.2f);
                        break;
                    case 1:
                        lu4Var2.T(true, true, 0.5f);
                        break;
                    case 2:
                        lu4Var2.T(true, true, 1.0f);
                        break;
                    case 3:
                        lu4Var2.T(true, true, 1.5f);
                        break;
                    default:
                        lu4Var2.T(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, on6.M0(2131744794, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: sk2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                lu4 lu4Var2 = lu4Var;
                switch (b32) {
                    case 0:
                        lu4Var2.T(true, true, 0.2f);
                        break;
                    case 1:
                        lu4Var2.T(true, true, 0.5f);
                        break;
                    case 2:
                        lu4Var2.T(true, true, 1.0f);
                        break;
                    case 3:
                        lu4Var2.T(true, true, 1.5f);
                        break;
                    default:
                        lu4Var2.T(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, on6.M0(2131744788, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: sk2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                lu4 lu4Var2 = lu4Var;
                switch (b32) {
                    case 0:
                        lu4Var2.T(true, true, 0.2f);
                        break;
                    case 1:
                        lu4Var2.T(true, true, 0.5f);
                        break;
                    case 2:
                        lu4Var2.T(true, true, 1.0f);
                        break;
                    case 3:
                        lu4Var2.T(true, true, 1.5f);
                        break;
                    default:
                        lu4Var2.T(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        xl8Var.g3 = p97Var;
        p97Var.F0(true, kub.E1);
        Context context2 = xl8Var.getContext();
        y93 y93Var = this.d;
        c8 c8Var = new c8(0, y93Var, context2, false, false);
        xl8Var.h3 = c8Var;
        c8Var.k(on6.M0(2131744795, null), R.drawable.msg_speed, null);
        xl8Var.a1(true);
        xl8Var.h3.setMinimumWidth(cm.M(196.0f));
        xl8Var.h3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(xl8Var.h3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) xl8Var.h3.getLayoutParams();
        if (on6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = cm.M(48.0f);
        xl8Var.h3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) xl8Var.g3.b);
        c8 c8Var2 = xl8Var.h3;
        c8Var2.T = new ml8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new nl8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(j6c.B8, y93Var, xl8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, zdf.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        xl8 xl8Var = this.x;
        if (!xl8Var.h1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = ep7.s1(xl8Var.g2).M0(Long.valueOf(-xl8Var.f1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = ep7.s1(xl8Var.g2).N0(M0.id);
        if (N0 == null) {
            N0 = sr7.a0(xl8Var.g2).H0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, on6.M0(2131743061, null), false, this.d).setOnClickListener(new xg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 14));
    }
}
