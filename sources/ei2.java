// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ei2 extends sec {
    public final hgc e;
    public final long f;
    public final fgc h;
    public String n;
    public sqa r;
    public boolean s = false;

    public ei2(hgc hgcVar, long j, fgc fgcVar) {
        this.e = hgcVar;
        this.f = j;
        this.h = fgcVar;
        di2 di2Var = new di2(this, (byte) 0);
        if (hgcVar.b) {
            di2Var.run();
        } else {
            hgcVar.e.add(di2Var);
        }
    }

    @Override // sec
    public final void Z(ArrayList arrayList, qec qecVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            hdc c = hdc.c(1, R.drawable.msg_archive_hide, ue6.M0(2131751192, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(hdc.D(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            pp1.o(2131751191, null, arrayList);
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !ae2.n0(chat)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String J3 = gl.J3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String J32 = gl.J3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !nm9.s(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                    }
                }
                long j2 = chat.id;
                hdc hdcVar = new hdc(11);
                hdcVar.x = true;
                hdcVar.y = -j2;
                hdcVar.M(j == j2);
                arrayList.add(hdcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            hdc c2 = hdc.c(2, R.drawable.msg_channel_create, ue6.M0(2131751189, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(hdc.D(null));
        sqa sqaVar = this.r;
        if (sqaVar != null) {
            sqaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // sec
    public final CharSequence a0() {
        return ue6.M0(2131751188, null);
    }

    @Override // sec
    public final void b0(hdc hdcVar, View view) {
        int i = hdcVar.d;
        fgc fgcVar = this.h;
        if (i == 1) {
            fgcVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (hdcVar.a == 12) {
                finishFragment();
                fgcVar.a(getMessagesController().M0(Long.valueOf(-hdcVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences e1 = fg7.e1();
        boolean z = r11.a;
        presentFragment(new u8(0));
        e1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // sec
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override // sec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        rqa F = this.simpleActionBar.F();
        getResourceProvider();
        sqa a = F.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new b20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(ue6.M0(2131745551, null));
        this.r.setContentDescription(ue6.M0(2131745551, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.s) {
            hgc hgcVar = this.e;
            hgcVar.b = false;
            hgcVar.e.add(new di2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
