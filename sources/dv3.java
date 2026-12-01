// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dv3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public dv3(qrb qrbVar) {
        this.a = (byte) 1;
        this.c = qrbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        ve6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((qrb) this.c).k0 == null || ((String) this.b) == null || zi9.b0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((gv3) obj).H(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                qrb qrbVar = (qrb) obj;
                ubb ubbVar = qrbVar.m0;
                if (qrbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (qrbVar.w() && qrbVar.a()) {
                            if (!qrbVar.B()) {
                                CharSequence q = qrbVar.q();
                                if (q != null) {
                                    gl.g(q);
                                }
                            }
                            qrbVar.t();
                            qrbVar.e(true);
                            v5f v5fVar = qrbVar.D;
                            if (v5fVar != null) {
                                v5fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!qrbVar.I() && (r = qrbVar.r(qrbVar.W, false)) != null) {
                            qrbVar.u = 0;
                            qrbVar.v = r.length();
                            qrbVar.t();
                            qrbVar.v();
                            gl.r(ubbVar);
                            gl.d3(ubbVar);
                        }
                    } else if (itemId == 3) {
                        if (qrbVar.k0 != null) {
                            String language = ve6.D0().y.getLanguage();
                            vs vsVar = qrbVar.k0;
                            CharSequence q2 = qrbVar.q();
                            String str = (String) this.b;
                            ubb ubbVar2 = new ubb(this, (byte) 21);
                            o oVar = vsVar.a;
                            u8c.L0(oVar.M, oVar.N, str, language, q2, null, ubbVar2);
                        }
                        qrbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (qrbVar.w()) {
                            lrb lrbVar = qrbVar.W;
                            a87 messageObject = lrbVar instanceof yc2 ? ((yc2) lrbVar).getMessageObject() : null;
                            if (messageObject != null && qrbVar.q() != null) {
                                qrbVar.H(qrbVar.u, qrbVar.v, messageObject);
                                qrbVar.e(true);
                            }
                        }
                        qrbVar.t();
                    } else if (itemId == 16908320) {
                        qrbVar.C();
                        qrbVar.t();
                    } else if (itemId == 16908322) {
                        qrbVar.G();
                        qrbVar.t();
                    } else {
                        qrbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((gv3) this.c).F();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, ve6.M0(2131746159, null));
                menu.add(0, 3, 2, ve6.M0(2131743603, null));
                menu.add(0, android.R.id.cut, 3, android.R.string.cut);
                menu.add(0, android.R.id.paste, 4, android.R.string.paste);
                menu.add(0, android.R.id.selectAll, 5, android.R.string.selectAll);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((gv3) this.c).E();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        qrb qrbVar;
        lrb lrbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((qrb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((qrb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (lrbVar = (qrbVar = (qrb) this.c).W) != null) {
                    CharSequence r = qrbVar.r(lrbVar, false);
                    if (!((qrb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((qrb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        qrb qrbVar2 = (qrb) this.c;
                        if (qrbVar2.Z || (qrbVar2.u <= 0 && qrbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((qrb) this.c) instanceof vm9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    qrb qrbVar3 = (qrb) this.c;
                    if (qrbVar3 instanceof vm9) {
                        try {
                            prb prbVar = qrbVar3.C;
                            context = prbVar != null ? prbVar.getContext() : a.b;
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                qrb qrbVar4 = (qrb) this.c;
                if (qrbVar4.k0 == null || qrbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    lxe.b(((qrb) this.c).q().toString(), new crb(this, menu), new crb(this, menu), false);
                }
                return true;
        }
    }

    public dv3(gv3 gv3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = gv3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
