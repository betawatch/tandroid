// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f4a implements TextWatcher {
    public final jz9 a = new jz9(this, 9);
    public final /* synthetic */ m4a b;

    public f4a(m4a m4aVar) {
        this.b = m4aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        m4a m4aVar = this.b;
        String obj = m4aVar.X1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        l4a l4aVar = m4aVar.b2;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = l4aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        l4aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                l4aVar.r = false;
                if (l4aVar.n >= 0) {
                    ConnectionsManager.getInstance(l4aVar.a).cancelRequest(l4aVar.n, true);
                    l4aVar.n = -1;
                }
                l4aVar.f = false;
                l4aVar.d.clear();
                l4aVar.h = false;
            } else {
                l4aVar.r = true;
                l4aVar.h = false;
            }
            l4aVar.b();
        }
        ccc cccVar = m4aVar.d2;
        if (cccVar != null) {
            cccVar.O(true);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        jz9 jz9Var = this.a;
        if (length <= 0) {
            gl.r(jz9Var);
            a();
        } else {
            gl.r(jz9Var);
            gl.e3(jz9Var, 300L);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
