// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cn extends eo {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cn(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // eo
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                dn dnVar = (dn) obj;
                if (dnVar.e != f) {
                    dnVar.e = f;
                    dnVar.g.invalidate();
                    break;
                }
                break;
            case 1:
                ((ImageReceiver) obj).i1 = f;
                break;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                break;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                break;
            case 4:
                ((mh3) obj).setClipProgress(f);
                break;
            case 5:
                ((x21) obj).setInOutOffset(f);
                break;
            case 6:
                bw1.Ed = (int) f;
                break;
            case 7:
                ((ld2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((p87) obj).d = f;
                break;
            case 9:
                ((q52) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((rw8) obj).setCrossfadeProgress(f);
                break;
            case 12:
                s69 s69Var = (s69) obj;
                s69Var.H = f;
                s69Var.c();
                s69Var.invalidateSelf();
                break;
            case 13:
                s69 s69Var2 = (s69) obj;
                s69Var2.I = f;
                s69Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                p3a p3aVar = (p3a) obj;
                if (p3aVar.a != f) {
                    p3aVar.a = f;
                    SecretMediaViewer secretMediaViewer = p3aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (!p3aVar.b) {
                        if (p3aVar.c) {
                            p3aVar.setTranslationY((1.0f - f) * ol.O(24.0f));
                        }
                        secretMediaViewer.Q.setAlpha(f);
                        break;
                    } else {
                        secretMediaViewer.R.setPivotX(r3.getWidth());
                        secretMediaViewer.R.setPivotY(r3.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        ulc ulcVar = secretMediaViewer.P;
                        if (ulcVar.y != f2) {
                            ulcVar.y = f2;
                            ulcVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                uqb uqbVar = (uqb) obj;
                uqbVar.setAnimationProgress(f);
                uqbVar.invalidate();
                break;
            case 18:
                vqb vqbVar = (vqb) obj;
                vqbVar.setAnimationProgress(f);
                vqbVar.invalidate();
                break;
            case 19:
                trb trbVar = (trb) obj;
                trbVar.setAnimationProgress(f);
                trbVar.invalidate();
                break;
            default:
                ((yhc) obj).C0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((dn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((mh3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((x21) obj).inOutOffset);
            case 6:
                return Float.valueOf(bw1.Ed);
            case 7:
                return Float.valueOf(((ld2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((p87) obj).d);
            case 9:
                return Float.valueOf(((q52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((rw8) obj).T);
            case 12:
                return Float.valueOf(((s69) obj).H);
            case 13:
                return Float.valueOf(((s69) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((p3a) obj).a);
            case 17:
                return Float.valueOf(((uqb) obj).s);
            case 18:
                return Float.valueOf(((vqb) obj).h);
            case 19:
                return Float.valueOf(((trb) obj).f);
            default:
                return Float.valueOf(((yhc) obj).u1);
        }
    }
}
