// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gka implements TextWatcher {
    public final fka a = new fka(this, 0);
    public final /* synthetic */ nka b;

    public gka(nka nkaVar) {
        this.b = nkaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        nka nkaVar = this.b;
        String obj = nkaVar.W1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        mka mkaVar = nkaVar.a2;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = mkaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        mkaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                mkaVar.r = false;
                if (mkaVar.n >= 0) {
                    ConnectionsManager.getInstance(mkaVar.a).cancelRequest(mkaVar.n, true);
                    mkaVar.n = -1;
                }
                mkaVar.f = false;
                mkaVar.d.clear();
                mkaVar.h = false;
            } else {
                mkaVar.r = true;
                mkaVar.h = false;
            }
            mkaVar.b();
        }
        suc sucVar = nkaVar.c2;
        if (sucVar != null) {
            sucVar.O(true);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        fka fkaVar = this.a;
        if (length <= 0) {
            cn.r(fkaVar);
            a();
        } else {
            cn.r(fkaVar);
            cn.h3(fkaVar, 300L);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
