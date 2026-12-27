// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class u27 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ u27(q57 q57Var, long j, long j2, ArrayList arrayList) {
        this.a = (byte) 1;
        this.b = q57Var;
        this.c = j;
        this.d = j2;
        this.e = arrayList;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        long j2;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                q57 q57Var = (q57) obj2;
                int[] iArr = (int[]) obj;
                q57Var.getClass();
                for (int i3 = 0; i3 < 9; i3++) {
                    if (iArr[i3] < 0) {
                        iArr[i3] = 0;
                    }
                }
                boolean z = tLObject instanceof Vector;
                long j3 = this.c;
                long j4 = this.d;
                if (z) {
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    int i4 = 0;
                    while (i4 < size) {
                        gnc gncVar = (gnc) vector.objects.get(i4);
                        TLRPC.MessagesFilter messagesFilter = gncVar.filter;
                        if (messagesFilter instanceof TLRPC.TL_inputMessagesFilterPhotoVideo) {
                            i2 = 0;
                        } else if (messagesFilter instanceof TLRPC.TL_inputMessagesFilterDocument) {
                            i2 = 1;
                        } else {
                            if (messagesFilter instanceof TLRPC.TL_inputMessagesFilterRoundVoice) {
                                i = 2;
                            } else if (messagesFilter instanceof TLRPC.TL_inputMessagesFilterUrl) {
                                i = 3;
                            } else if (messagesFilter instanceof TLRPC.TL_inputMessagesFilterMusic) {
                                i = 4;
                            } else if (messagesFilter instanceof TLRPC.TL_inputMessagesFilterGif) {
                                i = 5;
                            } else if (messagesFilter instanceof TLRPC.TL_inputMessagesFilterPhotos) {
                                i = 6;
                            } else if (messagesFilter instanceof TLRPC.TL_inputMessagesFilterVideo) {
                                i = 7;
                            } else if (messagesFilter instanceof TLRPC.TL_inputMessagesFilterPoll) {
                                i = 8;
                            } else {
                                j = j3;
                                j2 = j4;
                                i4++;
                                j3 = j;
                                j4 = j2;
                            }
                            i2 = i;
                        }
                        int i5 = gncVar.count;
                        iArr[i2] = i5;
                        long j5 = j3;
                        long j6 = j4;
                        q57Var.M1(i2, i5, j5, j6);
                        j = j5;
                        j2 = j6;
                        i4++;
                        j3 = j;
                        j4 = j2;
                    }
                }
                an.h3(new t27(q57Var, j3, j4, iArr, (byte) 2));
                break;
            case 1:
                q57 q57Var2 = (q57) obj2;
                ArrayList arrayList = (ArrayList) obj;
                long j7 = this.d;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    q57.P1(messages_messages.messages);
                    if (!messages_messages.messages.isEmpty()) {
                        q57Var2.getMessagesController().O0(Long.valueOf(this.c));
                        nz5.T(messages_messages.messages);
                        q57Var2.n(messages_messages.messages, messages_messages.users, messages_messages.chats, false, false);
                        q57Var2.getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
                        ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                        if (!arrayList2.isEmpty()) {
                            q57Var2.getMessagesStorage().a.b(new zo6((Object) q57Var2, (Object) arrayList2, j7, (byte) 2));
                            break;
                        }
                    }
                }
                q57Var2.getMessagesStorage().j2(j7, arrayList, false, -1, 0, false, null);
                break;
            case 2:
                geb gebVar = (geb) obj2;
                qhe qheVar = (qhe) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    kq7.w1(gebVar.a).f4((TLRPC.Updates) tLObject, false);
                }
                an.h3(new ef5(gebVar, qheVar, tL_error, tLObject, this.c, this.d));
                break;
            default:
                an.h3(new a55(obj2, tLObject, (TLObject) obj, this.c, this.d, (byte) 1));
                break;
        }
    }

    public /* synthetic */ u27(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = j2;
    }
}
