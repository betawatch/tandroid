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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h88 extends f9 {
    public boolean c;
    public final /* synthetic */ g63 d;
    public final /* synthetic */ cfb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ k88 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ m88 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h88(m88 m88Var, Context context, g63 g63Var, g63 g63Var2, cfb cfbVar, boolean z, boolean z2, boolean z3, Context context2, k88 k88Var, boolean[] zArr) {
        super(context, g63Var, true);
        this.x = m88Var;
        this.d = g63Var2;
        this.e = cfbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = k88Var;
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
    @Override // f9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        TL_stories.StoryItem storyItem;
        g63 g63Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        l88 l88Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        g63 g63Var2;
        g63 g63Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final h88 h88Var;
        g63 g63Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        g63 g63Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        ArrayList arrayList;
        byte b;
        ab6 ab6Var;
        TLRPC.GroupCall groupCall;
        ab6 ab6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        g63 g63Var6;
        Context context;
        ArrayList arrayList2;
        TLObject tLObject;
        rab rabVar;
        gm[] gmVarArr;
        g63 g63Var7;
        Context context2;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet i1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        TLRPC.InputStickerSet i12;
        TL_stories.StoryItem storyItem3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat M03;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b2;
        g63 g63Var8;
        g63 g63Var9;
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
        m88 m88Var = this.x;
        g63 g63Var10 = m88Var.l0;
        l88 l88Var2 = m88Var.y1;
        boolean z4 = this.h;
        Context context3 = this.r;
        final cfb cfbVar = this.e;
        final g63 g63Var11 = this.d;
        if (z4 || l88Var2.b != null) {
            TL_stories.StoryItem storyItem4 = l88Var2.a;
            if (l88Var2.b != null) {
                storyItem = storyItem4;
                g63Var = g63Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, sc6.M0(2131752562, null), false, g63Var11).setOnClickListener(new c88(this, (byte) 0));
            } else {
                storyItem = storyItem4;
                g63Var = g63Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(m88Var.m1 || m88Var.C1.g(m88Var.l1)) || l88Var2.f || (storyItem2 = l88Var2.a) == null) {
                l88Var = l88Var2;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                gv5 gv5Var = new gv5(actionBarPopupWindow$ActionBarPopupWindowLayout2, g63Var);
                gv5Var.b(R.drawable.ic_ab_back, sc6.M0(2131753741, null), new ow2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                gv5Var.k();
                l88Var = l88Var2;
                h8b A = m88Var.getStoriesController().A(m88Var.l1, true);
                h8b A2 = m88Var.C1.A(m88Var.l1, false);
                boolean z5 = A2 != null && A2.a();
                g63 g63Var12 = g63Var;
                g63Var = g63Var12;
                gv5.e(gv5Var, A, hashSet, z5, new a88(this, g63Var, storyItem2), new ku0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) g63Var12, (byte) 15));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(gv5Var.G);
                a8 a8Var = new a8(0, g63Var, m88Var.getContext(), false, false);
                m88Var.o3 = a8Var;
                a8Var.j(sc6.M0(2131744454, null), R.drawable.menu_album_add, null);
                a8 a8Var2 = m88Var.o3;
                a8Var2.Q = new b88(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                a8Var2.setOnClickListener(new c88(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(m88Var.o3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                j8 j8Var = new j8(pqb.H8, g63Var, m88Var.getContext());
                j8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(j8Var, que.o(-1, 8));
            }
            byte b4 = 13;
            if (m88Var.m1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i6 = m88Var.m2;
                mcb mcbVar = isEmpty ? new mcb(3, i6, new ArrayList()) : new mcb(i6, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                g63Var2 = g63Var;
                a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, sc6.M0(2131742501, null), false, g63Var2);
                c.setSubtext(mcbVar.toString());
                c.setOnClickListener(new ix4(this, mcbVar, storyItem, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                g63Var2 = g63Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (m88Var.m1 || this.f) {
                j8 j8Var2 = new j8(pqb.H8, g63Var2, m88Var.getContext());
                j8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(j8Var2, que.o(-1, 8));
            }
            if (!m88Var.M2 && !l88Var.f && ((m88Var.A0() || ce7.s1(m88Var.m2).k5()) && this.n)) {
                a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, sc6.M0(m88Var.A0() ? 2131751245 : 2131751177, null), false, g63Var2);
                m88Var.c1 = c2;
                g63 g63Var13 = g63Var2;
                g63Var2 = g63Var13;
                c2.setOnClickListener(new mh(this, g63Var13, this.r, cfbVar, this.s, (byte) 12));
                if (m88Var.C1.L(m88Var.l1) && l88Var.e && !kha.b()) {
                    m88Var.c1.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem5 = l88Var.a;
            if (storyItem5 == null || !l88Var.e || l88Var.f || !(storyItem5.pinned || m88Var.B0())) {
                g63Var3 = g63Var2;
            } else {
                g63Var3 = g63Var2;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, sc6.M0(2131744320, null), false, g63Var2).setOnClickListener(new mh(this, this.r, storyItem, cfbVar, this.s, (byte) 13));
            }
            if ((m88Var.m1 || (m88Var.n1 && ce7.s1(m88Var.m2).O1().g(storyItem.dialogId))) && !l88Var.f) {
                boolean z6 = storyItem.pinned;
                boolean z7 = !z6;
                if (m88Var.m1) {
                    if (z6) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745629;
                        str = null;
                    }
                    M0 = sc6.M0(i, str);
                } else {
                    M0 = sc6.M0(!z6 ? 2131745630 : 2131746031, null);
                }
                g63 g63Var14 = g63Var3;
                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, g63Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                n73 n73Var = new n73(this, storyItem, z7, g63Var14, (byte) 4);
                h88Var = this;
                g63Var4 = g63Var14;
                c3.setOnClickListener(n73Var);
            } else {
                h88Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                g63Var4 = g63Var3;
            }
            h88Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (m88Var.M2 || l88Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                g63Var5 = g63Var4;
            } else {
                if (l88Var.e) {
                    i3 = 2131745628;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745659;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                g63Var5 = g63Var4;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, sc6.M0(i3, str3), false, g63Var5).setOnClickListener(new c88(h88Var, (byte) 11));
            }
            if (!ce7.s1(m88Var.m2).M3() && !l88Var.f && !m88Var.n1) {
                m88Var.s0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (m88Var.n1 && m88Var.E2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, sc6.M0(2131751719, null), false, g63Var5).setOnClickListener(new c88(h88Var, (byte) 12));
            }
            if (m88Var.E2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, sc6.M0(2131752955, null), false, g63Var5).setOnClickListener(new c88(h88Var, b4));
            }
            TL_stories.StoryItem storyItem6 = l88Var.a;
            if (storyItem6 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem6.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (ab6Var2 = ab6.N) != null && ab6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    ab6 ab6Var3 = ab6.N;
                    boolean z8 = ab6Var3 != null && ab6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = sc6.M0(2131743496, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = sc6.M0(2131748060, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, g63Var5).setOnClickListener(new v6((byte) 6, h88Var, z8));
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, sc6.M0(2131754747, str2), false, g63Var5).setOnClickListener(new c88(h88Var, (byte) 14));
                }
            }
            if (l88Var.f) {
                final byte b5 = 0;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, sc6.M0(2131746941, null), false, g63Var5).setOnClickListener(new View.OnClickListener(h88Var) { // from class: d88
                    public final /* synthetic */ h88 b;

                    {
                        this.b = h88Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        cfb cfbVar2 = cfbVar;
                        h88 h88Var2 = this.b;
                        switch (b6) {
                            case 0:
                                h88 h88Var3 = h88Var2.x.d1;
                                if (h88Var3 != null) {
                                    h88Var3.a();
                                }
                                cfbVar2.S();
                                break;
                            default:
                                h88 h88Var4 = h88Var2.x.d1;
                                if (h88Var4 != null) {
                                    h88Var4.a();
                                }
                                cfbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (l88Var.f && (m88Var.l1 == pdc.h(m88Var.m2).e() || fd2.w(14, ce7.s1(m88Var.m2).M0(Long.valueOf(-m88Var.l1))) || ((ab6Var = cfbVar.B0) != null && l88Var.i(ab6Var.j()) && (groupCall = cfbVar.B0.s) != null && groupCall.creator))) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, sc6.M0(2131748536, null), false, g63Var5).setOnClickListener(new e88(h88Var, g63Var5, cfbVar, (byte) 0));
            }
            if (l88Var.f) {
                a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, sc6.M0(2131748566, null), false, g63Var5);
                int i7 = pqb.q7;
                c4.h(0.12f, i7);
                c4.d(g63Var5.h(i7), g63Var5.h(i7));
                c4.setOnClickListener(new e88(h88Var, g63Var5, cfbVar, (byte) 1));
            }
            if (!l88Var.f) {
                if (!m88Var.m1) {
                    s8b O1 = ce7.s1(m88Var.m2).O1();
                    TL_stories.StoryItem storyItem7 = l88Var.a;
                    int i8 = O1.a;
                    if (storyItem7 != null) {
                        if (storyItem7.dialogId != pdc.h(i8).e()) {
                            if (storyItem7.dialogId > 0) {
                                TLRPC.User X1 = ce7.s1(i8).X1(Long.valueOf(storyItem7.dialogId));
                                if (X1 != null) {
                                    if (X1.bot) {
                                    }
                                }
                            }
                            if (storyItem7.dialogId < 0) {
                                TLRPC.Chat M04 = ce7.s1(i8).M0(Long.valueOf(-storyItem7.dialogId));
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
                a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, sc6.M0(2131751555, null), false, g63Var5);
                int i9 = pqb.q7;
                c5.h(0.12f, i9);
                c5.d(g63Var5.h(i9), g63Var5.h(i9));
                b = 1;
                c5.setOnClickListener(new c88(h88Var, b));
                r22 = (l88Var != null || (storyItem3 = l88Var.a) == null || (messageMedia = storyItem3.media) == null || (!y57.V2(messageMedia.document) && ((photo = l88Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (l88Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem8 = l88Var.a;
                    if (storyItem8 != null && storyItem8.media_areas != null) {
                        for (int i10 = 0; i10 < l88Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = l88Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = vl.e(m88Var.m2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (i12 = y57.i1(e)) != null && !hashSet2.contains(Long.valueOf(i12.id))) {
                                        hashSet2.add(Long.valueOf(i12.id));
                                        arrayList4.add(i12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem9 = l88Var.a;
                    if (storyItem9 == null || (arrayList3 = storyItem9.entities) == null || arrayList3.isEmpty()) {
                        r8b r8bVar = l88Var.b;
                        if (r8bVar != null && (rabVar = r8bVar.c) != null) {
                            if (rabVar.T0 != null) {
                                for (int i11 = 0; i11 < l88Var.b.c.T0.size(); i11++) {
                                    dhc dhcVar = (dhc) l88Var.b.c.T0.get(i11);
                                    if (dhcVar.a == 4 && (mediaArea = dhcVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = vl.e(m88Var.m2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (i1 = y57.i1(e2)) != null && !hashSet2.contains(Long.valueOf(i1.id))) {
                                                hashSet2.add(Long.valueOf(i1.id));
                                                arrayList4.add(i1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = l88Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (gmVarArr = (gm[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), gm.class)) != null) {
                                int i13 = 0;
                                while (i13 < gmVarArr.length) {
                                    gm gmVar = gmVarArr[i13];
                                    TLRPC.Document document = gmVar.document;
                                    if (document == null) {
                                        g63Var7 = g63Var5;
                                        document = vl.e(m88Var.m2, gmVar.documentId);
                                    } else {
                                        g63Var7 = g63Var5;
                                    }
                                    if (document == null) {
                                        context2 = context3;
                                    } else {
                                        TLRPC.InputStickerSet i14 = y57.i1(document);
                                        context2 = context3;
                                        if (!hashSet2.contains(Long.valueOf(i14.id))) {
                                            hashSet2.add(Long.valueOf(i14.id));
                                            arrayList4.add(i14);
                                        }
                                    }
                                    i13++;
                                    context3 = context2;
                                    g63Var5 = g63Var7;
                                }
                            }
                        }
                    } else {
                        for (int i15 = 0; i15 < l88Var.a.entities.size(); i15++) {
                            TLRPC.MessageEntity messageEntity = l88Var.a.entities.get(i15);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = vl.e(m88Var.m2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet i16 = y57.i1(document2);
                                    if (!hashSet2.contains(Long.valueOf(i16.id))) {
                                        hashSet2.add(Long.valueOf(i16.id));
                                        arrayList4.add(i16);
                                    }
                                }
                            }
                        }
                    }
                    g63Var6 = g63Var5;
                    context = context3;
                    arrayList2 = arrayList4;
                } else {
                    g63Var6 = g63Var5;
                    context = context3;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r22 == 0 || z10) {
                    g63 g63Var15 = g63Var6;
                    j8 j8Var3 = new j8(pqb.H8, g63Var15, context);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var3, que.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = l88Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    jab jabVar = new jab(h88Var.r, m88Var.m2, tLObject, l88Var.a, r22, arrayList2, g63Var15);
                    jabVar.setOnClickListener(new vw5(h88Var, jabVar, (byte) 19));
                    jabVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(jabVar, que.o(-1, -2));
                }
                return;
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = dr7.p(m88Var.l1, 0L, false);
            boolean b0 = NotificationsCustomSettingsActivity.b0(m88Var.m2, m88Var.l1);
            long j2 = m88Var.l1;
            int i17 = m88Var.m2;
            if (j2 > 0) {
                ?? X12 = ce7.s1(i17).X1(Long.valueOf(m88Var.l1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = ce7.s1(i17).M0(Long.valueOf(-m88Var.l1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : cec.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (cec.C(m88Var.l1) || m88Var.A0()) {
                b2 = 5;
                g63Var8 = g63Var11;
                h88Var = this;
            } else {
                if (b0) {
                    chat2 = M03;
                    j = 0;
                    a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, sc6.M0(2131747582, null), false, g63Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: f88
                        public final /* synthetic */ h88 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            g63 g63Var16 = g63Var11;
                            String str7 = p;
                            h88 h88Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    m88 m88Var2 = h88Var2.x;
                                    ce7.s1(m88Var2.m2).X3.edit().putBoolean("stories_" + str7, false).apply();
                                    dr7.n(m88Var2.m2).c0(m88Var2.l1, 0L, true);
                                    w21 V = new e31(m88Var2.M0, g63Var16).V(Arrays.asList(tLObject2), gl.T2(sc6.a0("NotificationsStoryMutedHint", null, 2131747581, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    h88 h88Var3 = m88Var2.d1;
                                    if (h88Var3 != null) {
                                        h88Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    m88 m88Var3 = h88Var2.x;
                                    ce7.s1(m88Var3.m2).X3.edit().putBoolean("stories_" + str7, true).apply();
                                    dr7.n(m88Var3.m2).c0(m88Var3.l1, 0L, true);
                                    w21 V2 = new e31(m88Var3.M0, g63Var16).V(Arrays.asList(tLObject2), gl.T2(sc6.a0("NotificationsStoryUnmutedHint", null, 2131747578, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    h88 h88Var4 = m88Var3.d1;
                                    if (h88Var4 != null) {
                                        h88Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    g63Var8 = g63Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    chat2 = M03;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    a8 c7 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, sc6.M0(2131747579, null), false, g63Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: f88
                        public final /* synthetic */ h88 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            g63 g63Var16 = g63Var11;
                            String str7 = p;
                            h88 h88Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    m88 m88Var2 = h88Var2.x;
                                    ce7.s1(m88Var2.m2).X3.edit().putBoolean("stories_" + str7, false).apply();
                                    dr7.n(m88Var2.m2).c0(m88Var2.l1, 0L, true);
                                    w21 V = new e31(m88Var2.M0, g63Var16).V(Arrays.asList(tLObject2), gl.T2(sc6.a0("NotificationsStoryMutedHint", null, 2131747581, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    h88 h88Var3 = m88Var2.d1;
                                    if (h88Var3 != null) {
                                        h88Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    m88 m88Var3 = h88Var2.x;
                                    ce7.s1(m88Var3.m2).X3.edit().putBoolean("stories_" + str7, true).apply();
                                    dr7.n(m88Var3.m2).c0(m88Var3.l1, 0L, true);
                                    w21 V2 = new e31(m88Var3.M0, g63Var16).V(Arrays.asList(tLObject2), gl.T2(sc6.a0("NotificationsStoryUnmutedHint", null, 2131747578, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    h88 h88Var4 = m88Var3.d1;
                                    if (h88Var4 != null) {
                                        h88Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    g63Var8 = g63Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                ot6.d0(m88Var.m2).P0(true);
                boolean z11 = (user2 == null || user2.contact || !ot6.d0(m88Var.m2).I(m88Var.l1)) ? z : true;
                if (m88Var.l1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || fd2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    h88Var = this;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, sc6.M0(2131744397, null), false, g63Var8).setOnClickListener(new c88(h88Var, (byte) 3));
                } else {
                    h88Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, sc6.M0(2131743561, null), false, g63Var8).setOnClickListener(new c88(h88Var, b2));
                        } else {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, sc6.M0(2131754138, null), false, g63Var8).setOnClickListener(new c88(h88Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (l88Var2.f) {
                g63Var9 = g63Var8;
                final byte b8 = 1;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, sc6.M0(2131746941, null), false, g63Var8).setOnClickListener(new View.OnClickListener(h88Var) { // from class: d88
                    public final /* synthetic */ h88 b;

                    {
                        this.b = h88Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        cfb cfbVar2 = cfbVar;
                        h88 h88Var2 = this.b;
                        switch (b62) {
                            case 0:
                                h88 h88Var3 = h88Var2.x.d1;
                                if (h88Var3 != null) {
                                    h88Var3.a();
                                }
                                cfbVar2.S();
                                break;
                            default:
                                h88 h88Var4 = h88Var2.x.d1;
                                if (h88Var4 != null) {
                                    h88Var4.a();
                                }
                                cfbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                g63Var9 = g63Var8;
            }
            if (ce7.s1(m88Var.m2).M3() || !l88Var2.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = ce7.s1(m88Var.m2).R3;
                int i18 = 2131744155;
                if (pdc.h(m88Var.m2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i18 = 2131744158;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M05 = sc6.M0(i18, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M05, false, g63Var10).setOnClickListener(new v6(b2, m88Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = m88Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    b78 b78Var = new b78(m88Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = gl.M(24.0f);
                    int M2 = gl.M(24.0f);
                    b78Var.e = M;
                    b78Var.f = M2;
                    int M3 = gl.M(1.0f);
                    int i19 = -gl.M(2.0f);
                    b78Var.s = M3;
                    b78Var.w = i19;
                    a8 c8 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, sc6.M0(2131744155, null), false, g63Var10);
                    c8.setOnClickListener(new u68(m88Var, (byte) 11));
                    c8.setIcon(b78Var);
                }
            }
            if (m88Var.M2 || !m88Var.C2 || l88Var2.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                g63Var5 = g63Var9;
            } else {
                if (pdc.h(m88Var.m2).p()) {
                    g63Var5 = g63Var9;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, sc6.M0(2131745649, null), false, g63Var5).setOnClickListener(new c88(h88Var, (byte) 6));
                } else {
                    g63Var5 = g63Var9;
                    if (!ce7.s1(m88Var.m2).M3()) {
                        Drawable drawable2 = context3.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        b78 b78Var2 = new b78(context3.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        a8 c9 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, sc6.M0(2131745649, null), false, g63Var5);
                        c9.setIcon(b78Var2);
                        c9.setOnClickListener(new ix4(h88Var, c9, cfbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!ce7.s1(m88Var.m2).M3() && !m88Var.n1) {
                m88Var.s0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (m88Var.E2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, sc6.M0(2131751719, null), false, g63Var5).setOnClickListener(new c88(h88Var, (byte) 7));
            }
            if (m88Var.E2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, sc6.M0(2131752955, null), false, g63Var5).setOnClickListener(new c88(h88Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem10 = l88Var2.a;
            if (storyItem10 != null) {
                if (storyItem10.translated && TextUtils.equals(storyItem10.translatedLng, i6c.H0())) {
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, sc6.M0(2131749050, null), false, g63Var5).setOnClickListener(new c88(h88Var, (byte) 9));
                } else {
                    r7c r7cVar = ce7.s1(m88Var.m2).j4;
                    TL_stories.StoryItem storyItem11 = l88Var2.a;
                    r7cVar.getClass();
                    if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !yv3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, i6c.H0())) || ((str4 = storyItem11.detectedLng) != null && !r7cVar.v(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, sc6.M0(2131743603, null), false, g63Var5).setOnClickListener(new c88(h88Var, (byte) 10));
                        h88Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, l88Var2.a);
                        if (!m88Var.M2 && !cec.C(m88Var.l1) && !m88Var.A0()) {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, sc6.M0(2131745949, null), false, g63Var5).setOnClickListener(new e88(h88Var, cfbVar, g63Var5));
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        l88Var = l88Var2;
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            h88Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, l88Var2.a);
            if (!m88Var.M2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, sc6.M0(2131745949, null), false, g63Var5).setOnClickListener(new e88(h88Var, cfbVar, g63Var5));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            l88Var = l88Var2;
        }
        b = 1;
        arrayList = null;
        if (l88Var != null) {
        }
        if (l88Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r22 == 0) {
        }
        g63 g63Var152 = g63Var6;
        j8 j8Var32 = new j8(pqb.H8, g63Var152, context);
        j8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var32, que.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = l88Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        jab jabVar2 = new jab(h88Var.r, m88Var.m2, tLObject, l88Var.a, r22, arrayList2, g63Var152);
        jabVar2.setOnClickListener(new vw5(h88Var, jabVar2, (byte) 19));
        jabVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(jabVar2, que.o(-1, -2));
    }

    @Override // f9
    public final void k() {
        if (!this.c && !this.w[0]) {
            gl.d3(new x78(this, (byte) 3));
        }
        m88 m88Var = this.x;
        m88Var.d1 = null;
        m88Var.c1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        l88 l88Var;
        boolean z2 = this.f;
        m88 m88Var = this.x;
        if (!z2 || ((l88Var = m88Var.y1) != null && l88Var.b != null)) {
            m88Var.m3 = null;
            m88Var.n3 = null;
            return;
        }
        Context context = m88Var.getContext();
        hl8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final rn4 rn4Var = new rn4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 18);
        vy6 vy6Var = new vy6((byte) 22);
        a8[] a8VarArr = new a8[5];
        vy6Var.d = a8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        vy6Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, sc6.M0(2131753741, null), false, null);
        c.setOnClickListener(new x60(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(gl.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (sc6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = gl.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        v7 v7Var = new v7(context, null);
        vy6Var.c = v7Var;
        v7Var.setMinimumWidth(gl.M(196.0f));
        v7Var.setDrawShadow(false);
        v7Var.setBackgroundColor(-14540254);
        v7Var.setTextColor(-1);
        v7Var.setOnValueChange(new t82(rn4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, que.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(gl.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (sc6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = gl.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, sc6.M0(2131744912, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: nh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                rn4 rn4Var2 = rn4Var;
                switch (b3) {
                    case 0:
                        rn4Var2.a0(true, true, 0.2f);
                        break;
                    case 1:
                        rn4Var2.a0(true, true, 0.5f);
                        break;
                    case 2:
                        rn4Var2.a0(true, true, 1.0f);
                        break;
                    case 3:
                        rn4Var2.a0(true, true, 1.5f);
                        break;
                    default:
                        rn4Var2.a0(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        a8VarArr[0] = c2;
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, sc6.M0(2131744915, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: nh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                rn4 rn4Var2 = rn4Var;
                switch (b32) {
                    case 0:
                        rn4Var2.a0(true, true, 0.2f);
                        break;
                    case 1:
                        rn4Var2.a0(true, true, 0.5f);
                        break;
                    case 2:
                        rn4Var2.a0(true, true, 1.0f);
                        break;
                    case 3:
                        rn4Var2.a0(true, true, 1.5f);
                        break;
                    default:
                        rn4Var2.a0(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        a8VarArr[1] = c3;
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, sc6.M0(2131744916, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: nh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                rn4 rn4Var2 = rn4Var;
                switch (b32) {
                    case 0:
                        rn4Var2.a0(true, true, 0.2f);
                        break;
                    case 1:
                        rn4Var2.a0(true, true, 0.5f);
                        break;
                    case 2:
                        rn4Var2.a0(true, true, 1.0f);
                        break;
                    case 3:
                        rn4Var2.a0(true, true, 1.5f);
                        break;
                    default:
                        rn4Var2.a0(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        a8VarArr[2] = c4;
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, sc6.M0(2131744919, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: nh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                rn4 rn4Var2 = rn4Var;
                switch (b32) {
                    case 0:
                        rn4Var2.a0(true, true, 0.2f);
                        break;
                    case 1:
                        rn4Var2.a0(true, true, 0.5f);
                        break;
                    case 2:
                        rn4Var2.a0(true, true, 1.0f);
                        break;
                    case 3:
                        rn4Var2.a0(true, true, 1.5f);
                        break;
                    default:
                        rn4Var2.a0(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        a8VarArr[3] = c5;
        a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, sc6.M0(2131744913, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: nh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                rn4 rn4Var2 = rn4Var;
                switch (b32) {
                    case 0:
                        rn4Var2.a0(true, true, 0.2f);
                        break;
                    case 1:
                        rn4Var2.a0(true, true, 0.5f);
                        break;
                    case 2:
                        rn4Var2.a0(true, true, 1.0f);
                        break;
                    case 3:
                        rn4Var2.a0(true, true, 1.5f);
                        break;
                    default:
                        rn4Var2.a0(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        a8VarArr[4] = c6;
        m88Var.m3 = vy6Var;
        vy6Var.C0(true, cfb.B1);
        Context context2 = m88Var.getContext();
        g63 g63Var = this.d;
        a8 a8Var = new a8(0, g63Var, context2, false, false);
        m88Var.n3 = a8Var;
        a8Var.j(sc6.M0(2131744920, null), R.drawable.msg_speed, null);
        m88Var.g1(true);
        m88Var.n3.setMinimumWidth(gl.M(196.0f));
        m88Var.n3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(m88Var.n3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) m88Var.n3.getLayoutParams();
        if (sc6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = gl.M(48.0f);
        m88Var.n3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) m88Var.m3.b);
        a8 a8Var2 = m88Var.n3;
        a8Var2.Q = new b88(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        a8Var2.setOnClickListener(new c88(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            j8 j8Var = new j8(pqb.H8, g63Var, m88Var.getContext());
            j8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, que.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        m88 m88Var = this.x;
        if (!m88Var.n1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = ce7.s1(m88Var.m2).M0(Long.valueOf(-m88Var.l1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = ce7.s1(m88Var.m2).N0(M0.id);
        if (N0 == null) {
            N0 = rg7.a0(m88Var.m2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, sc6.M0(2131743186, null), false, this.d).setOnClickListener(new bg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 13));
    }
}
